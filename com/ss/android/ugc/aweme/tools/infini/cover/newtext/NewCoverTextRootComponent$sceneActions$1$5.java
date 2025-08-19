package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C0XNL;
import X.C1372660liP;
import X.C1883160yzn;
import X.C2274291DtI;
import X.C762210ToO;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.VideoCoverEditTextTemplateHistoryAB;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS78S0200100_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Effect, Unit> {
    public NewCoverTextRootComponent$sceneActions$1$5(Object obj) {
        super(1, obj, NewCoverTextRootComponent.class, "onClickTemplate", "onClickTemplate(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
        invoke2(effect);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final Effect p0) {
        final String strOptString;
        Effect effect;
        String id;
        String effectId;
        String string;
        Effect effect2;
        String extra;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        newCoverTextRootComponent.getClass();
        String strOptString2 = "onClickTemplate";
        try {
            strOptString = new JSONObject(p0.getExtra()).optString("source");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.new23.new30", "onClickTemplate", "java/lang/Exception", ProfileManager.VERSION);
            strOptString = null;
        }
        C1372660liP c1372660liP = newCoverTextRootComponent.z;
        if (c1372660liP != null) {
            effect = c1372660liP.LIZ;
        } else {
            effect = null;
        }
        try {
            if (effect != null) {
                extra = effect.getExtra();
            } else {
                extra = null;
            }
            strOptString2 = new JSONObject(extra).optString("source");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.cov.new23.new30", strOptString2, "java/lang/Exception", ProfileManager.VERSION);
            strOptString2 = null;
        }
        if (effect != null) {
            id = effect.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id, p0.getId()) && Intrinsics.areEqual(strOptString2, "__local__recent_use")) {
            p0.setUnzipPath(effect.getUnzipPath());
            p0.setZipPath(effect.getZipPath());
            p0.setPanel(effect.getPanel());
        }
        C1372660liP c1372660liP2 = newCoverTextRootComponent.z;
        if (c1372660liP2 != null && (effect2 = c1372660liP2.LIZ) != null) {
            effectId = effect2.getEffectId();
        } else {
            effectId = null;
        }
        if (Intrinsics.areEqual(effectId, p0.getEffectId()) && Intrinsics.areEqual(strOptString, strOptString2)) {
            return;
        }
        if (Intrinsics.areEqual(strOptString, "__local__recent_use")) {
            string = C2274291DtI.LJFF(newCoverTextRootComponent).getString(R.string.__res_0x7f1171a2);
        } else {
            string = C2274291DtI.LJFF(newCoverTextRootComponent).getString(R.string.__res_0x7f1171a1);
        }
        Intrinsics.checkNotNull(string);
        NoteMobUtils.LJJJJ(newCoverTextRootComponent.getCreationData(), p0.getEffectId(), string, p0.getName());
        NoteMobUtils.LJJIIZI(newCoverTextRootComponent.getCreationData(), string, "click");
        final Effect effect3 = newCoverTextRootComponent.A;
        newCoverTextRootComponent.A = p0;
        TextTemplateEffectHelper textTemplateEffectHelperZ0 = newCoverTextRootComponent.z0();
        textTemplateEffectHelperZ0.getClass();
        final boolean zLJIJJ = textTemplateEffectHelperZ0.LJIIIZ().LJIJJ(p0);
        InterfaceC679930Qey interfaceC679930Qey = newCoverTextRootComponent.B;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            InterfaceC679930Qey interfaceC679930Qey2 = newCoverTextRootComponent.B;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.dismiss();
            }
            newCoverTextRootComponent.B = null;
        }
        if (!zLJIJJ) {
            Activity activityLJ = C2274291DtI.LJ(newCoverTextRootComponent);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZIZ = true;
            String string2 = activityLJ.getString(R.string.__res_0x7f11717e);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = string2;
            c1883160yzn.LIZLLL = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent$onClickTemplate$1$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, NewCoverTextRootComponent$onClickTemplate$1$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(NewCoverTextRootComponent$onClickTemplate$1$1$1 newCoverTextRootComponent$onClickTemplate$1$1$1, View view) {
                    String simpleName;
                    newCoverTextRootComponent.A = effect3;
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = -1;
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    intRef2.element = -1;
                    if (Intrinsics.areEqual(strOptString, "__local__recent_use")) {
                        intRef2.element = 0;
                        intRef.element = CollectionsKt___CollectionsKt.indexOf((List<? extends Effect>) newCoverTextRootComponent.r, effect3);
                    } else {
                        intRef2.element = 1;
                        intRef.element = CollectionsKt___CollectionsKt.indexOf((List<? extends Effect>) newCoverTextRootComponent.o, effect3);
                    }
                    if (VideoCoverEditTextTemplateHistoryAB.LIZ()) {
                        newCoverTextRootComponent.setState(new ALambdaS482S0200000_9(intRef2, intRef, 203));
                    } else {
                        newCoverTextRootComponent.setState(new ALambdaS893S0100000_9(intRef, 784));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(newCoverTextRootComponent$onClickTemplate$1$1$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.cov.new23.NewCoverTextRootComponent$onClickTemplate$1$1$1", "com_ss_android_ugc_aweme_tools_infini_cover_newtext_NewCoverTextRootComponent$onClickTemplate$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1532, creativeStyleProgressBuilder);
            newCoverTextRootComponent.B = interfaceC679930QeyLIZ;
            interfaceC679930QeyLIZ.show();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (C762210ToO.LIZ(p0)) {
            newCoverTextRootComponent.z0().LIZJ(p0, new ALambdaS38S0200100_29(newCoverTextRootComponent, p0, jCurrentTimeMillis, 9), new ALambdaS913S0100000_29(newCoverTextRootComponent, 711), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent$onClickTemplate$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect4, String str, List<String> list, List<String> list2) {
                    Effect effect5 = effect4;
                    String dependString = str;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect5, "effect");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    newCoverTextRootComponent.O0(0, jCurrentTimeMillis, effect5.getEffectId(), "");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    newCoverTextRootComponent.t0(effect5, dependString, resId, resPath, jCurrentTimeMillis, zLJIJJ, null);
                    newCoverTextRootComponent.N0(jCurrentTimeMillis, jCurrentTimeMillis2, effect5.getEffectId());
                    return Unit.INSTANCE;
                }
            });
        } else {
            newCoverTextRootComponent.z0().LIZIZ(p0, new ALambdaS78S0200100_29(newCoverTextRootComponent, p0, jCurrentTimeMillis, 1), new ALambdaS913S0100000_29(newCoverTextRootComponent, 712), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent$onClickTemplate$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect4, String str, List<String> list, List<String> list2) {
                    String dependString = str;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect4, "<unused var>");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    newCoverTextRootComponent.O0(0, jCurrentTimeMillis, p0.getEffectId(), "");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    newCoverTextRootComponent.t0(p0, dependString, resId, resPath, jCurrentTimeMillis, zLJIJJ, null);
                    newCoverTextRootComponent.N0(jCurrentTimeMillis, jCurrentTimeMillis2, p0.getEffectId());
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
