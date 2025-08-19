package com.ss.android.ugc.aweme.tools.infini.cover.text;

import X.C0XNL;
import X.C1372660liP;
import X.C1383040lz9;
import X.C1883160yzn;
import X.C2274291DtI;
import X.C733600SjL;
import X.C734010Sk0;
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
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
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
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Effect, Unit> {
    public CoverTextRootComponent$sceneActions$1$4(Object obj) {
        super(1, obj, CoverTextRootComponent.class, "changeTextTemplate", "changeTextTemplate(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
        invoke2(effect);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final Effect p0) {
        String effectId;
        String str;
        C734010Sk0 c734010Sk0I0;
        Effect effect;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final CoverTextRootComponent coverTextRootComponent = (CoverTextRootComponent) this.receiver;
        C1372660liP c1372660liP = coverTextRootComponent.f13258t;
        if (c1372660liP != null && (effect = c1372660liP.LIZ) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (Intrinsics.areEqual(effectId, p0.getEffectId())) {
            if (coverTextRootComponent.r != null && (c734010Sk0I0 = coverTextRootComponent.I0()) != null) {
                C733600SjL c733600SjL = coverTextRootComponent.r;
                Intrinsics.checkNotNull(c733600SjL);
                c734010Sk0I0.Cf1(c733600SjL);
            }
            C1372660liP c1372660liP2 = coverTextRootComponent.f13258t;
            if (c1372660liP2 != null) {
                str = c1372660liP2.LJ;
            } else {
                str = null;
            }
            coverTextRootComponent.s = coverTextRootComponent.r;
            if (Intrinsics.areEqual(coverTextRootComponent.z, str)) {
                coverTextRootComponent.wm(true);
                return;
            }
            coverTextRootComponent.r = null;
            coverTextRootComponent.f13258t = null;
            String str2 = coverTextRootComponent.z;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            CoverTextRootScene coverTextRootSceneD0 = coverTextRootComponent.D0();
            String str4 = coverTextRootComponent.z;
            if (str4 != null) {
                str3 = str4;
            }
            coverTextRootComponent.P0(null, null, str2, coverTextRootSceneD0.LLJJJ(str3));
            return;
        }
        final Effect effect2 = coverTextRootComponent.u;
        coverTextRootComponent.u = p0;
        InterfaceC679930Qey interfaceC679930Qey = coverTextRootComponent.l;
        if (interfaceC679930Qey != null && interfaceC679930Qey.isShowing()) {
            InterfaceC679930Qey interfaceC679930Qey2 = coverTextRootComponent.l;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.dismiss();
            }
            coverTextRootComponent.l = null;
        }
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) coverTextRootComponent.p.getValue();
        textTemplateEffectHelper.getClass();
        if (!C1383040lz9.LIZ(textTemplateEffectHelper.LIZJ, p0.getEffectId())) {
            Activity activityLJ = C2274291DtI.LJ(coverTextRootComponent);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZIZ = true;
            String string = activityLJ.getString(R.string.__res_0x7f11717e);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = string;
            c1883160yzn.LIZLLL = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent$changeTextTemplate$1$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, CoverTextRootComponent$changeTextTemplate$1$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(CoverTextRootComponent$changeTextTemplate$1$1$1 coverTextRootComponent$changeTextTemplate$1$1$1, View view) {
                    String simpleName;
                    CoverTextRootComponent coverTextRootComponent2 = coverTextRootComponent;
                    Effect effect3 = effect2;
                    coverTextRootComponent2.u = effect3;
                    coverTextRootComponent.setState(new ALambdaS43S0001000_29(CollectionsKt___CollectionsKt.indexOf((List<? extends Effect>) coverTextRootComponent2.f13257m, effect3), 23));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(coverTextRootComponent$changeTextTemplate$1$1$1.toString());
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
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tex.CoverTextRootComponent$changeTextTemplate$1$1$1", "com_ss_android_ugc_aweme_tools_infini_cover_text_CoverTextRootComponent$changeTextTemplate$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1532, creativeStyleProgressBuilder);
            coverTextRootComponent.l = interfaceC679930QeyLIZ;
            interfaceC679930QeyLIZ.show();
        }
        if (C762210ToO.LIZ(p0)) {
            ((TextTemplateEffectHelper) coverTextRootComponent.p.getValue()).LIZJ(p0, new ALambdaS913S0100000_29(coverTextRootComponent, 733), new ALambdaS913S0100000_29(coverTextRootComponent, 734), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent$changeTextTemplate$4
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect3, String str5, List<String> list, List<String> list2) throws Throwable {
                    Effect effect4 = effect3;
                    String dependString = str5;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect4, "effect");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    coverTextRootComponent.t0(effect4, dependString, resId, resPath);
                    return Unit.INSTANCE;
                }
            });
        } else {
            ((TextTemplateEffectHelper) coverTextRootComponent.p.getValue()).LIZIZ(p0, new ALambdaS966S0100000_29(coverTextRootComponent, 64), new ALambdaS913S0100000_29(coverTextRootComponent, 735), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent$changeTextTemplate$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect3, String str5, List<String> list, List<String> list2) throws Throwable {
                    String dependString = str5;
                    List<String> resId = list;
                    List<String> resPath = list2;
                    Intrinsics.checkNotNullParameter(effect3, "<unused var>");
                    Intrinsics.checkNotNullParameter(dependString, "dependString");
                    Intrinsics.checkNotNullParameter(resId, "resId");
                    Intrinsics.checkNotNullParameter(resPath, "resPath");
                    coverTextRootComponent.t0(p0, dependString, resId, resPath);
                    return Unit.INSTANCE;
                }
            });
        }
        NoteMobUtils.LJJIJLIJ(coverTextRootComponent.getCreationData(), p0.getEffectId(), p0.getName(), coverTextRootComponent.getCreationData().getEditReportModel().getShootWay(), CreationReviewerExtKt.LJJIL(coverTextRootComponent.getCreationData()));
    }
}
