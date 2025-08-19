package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text;

import X.AbstractC1371610lgi;
import X.AbstractC714320RtL;
import X.C0R66;
import X.C0T36;
import X.C0U1U;
import X.C0U1W;
import X.C1360240lON;
import X.C1371280lgB;
import X.C1371380lgL;
import X.C1371480lgV;
import X.C1371500lgX;
import X.C1371540lgb;
import X.C1371550lgc;
import X.C1371560lgd;
import X.C1384460m1R;
import X.C1395270mIs;
import X.C1883160yzn;
import X.C1DRD;
import X.C1H2L;
import X.C1IGZ;
import X.C703150RbK;
import X.C714210RtA;
import X.C765610Tts;
import X.C857803Gr;
import X.InterfaceC679930Qey;
import X.InterfaceC769530U0m;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS593S0200000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class EffectTextManager implements C1IGZ {
    public static final /* synthetic */ int h = 0;
    public final Context a;
    public final InterfaceC769530U0m b;
    public final EffectTextViewModel c;
    public final NewCoverMob d;
    public AbstractC1371610lgi e;
    public final List<C0U1W> f;
    public final Lazy g;

    public final C0U1U LIZJ() {
        return this.b.LJIJI();
    }

    public final TextTemplateEffectHelper LIZLLL() {
        return (TextTemplateEffectHelper) this.g.getValue();
    }

    public final void LJIIIIZZ() {
        AbstractC1371610lgi abstractC1371610lgi = this.e;
        if (abstractC1371610lgi != null) {
            LIZJ().LJII(abstractC1371610lgi, false);
        }
    }

    public final void LIZ() {
        final boolean z;
        AbstractC1371610lgi abstractC1371610lgi = this.e;
        if (abstractC1371610lgi != null) {
            z = abstractC1371610lgi.LIZIZ;
            if (z) {
                Context context = this.a;
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = this.a.getString(R.string.__res_0x7f117193);
                c1drd.LIZIZ(this.a.getString(R.string.__res_0x7f117192), new DialogInterface.OnClickListener() { // from class: X.0lgY
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        this.a.LJI(z);
                    }
                });
                c1drd.LIZ(this.a.getString(R.string.__res_0x7f114dbc), new DialogInterface.OnClickListener() { // from class: X.0lgZ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                CreativeStyleDialogFactory.LIZ(context, 1901, c1drd).show();
                return;
            }
        } else {
            z = false;
        }
        LJI(z);
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJI(String layerID) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
    }

    public final void LJII(AbstractC1371610lgi abstractC1371610lgi) {
        this.e = abstractC1371610lgi;
        C1395270mIs.LIZJ(0L, new ALambdaS554S0200000_29(this, abstractC1371610lgi, 51));
    }

    public static String LIZIZ(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null)) != null && (!listSplit$default.isEmpty())) {
            return (String) listSplit$default.get(0);
        }
        return "";
    }

    @Override // X.C1IGZ
    public final void LJJJI(String layerID) {
        String str;
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        AbstractC1371610lgi abstractC1371610lgi = this.e;
        if (abstractC1371610lgi != null) {
            str = abstractC1371610lgi.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(layerID, str)) {
            LJII(null);
        }
        NewCoverMob newCoverMob = this.d;
        newCoverMob.getClass();
        newCoverMob.LIZJ.remove(layerID);
    }

    @Override // X.C1IGZ
    public final void LLIIL(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (layer instanceof AbstractC714320RtL) {
            if (layer instanceof C1371550lgc) {
                NewCoverMob newCoverMob = this.d;
                C1371550lgc c1371550lgc = (C1371550lgc) layer;
                String str = c1371550lgc.LJIILJJIL;
                if (str == null) {
                    str = "";
                }
                newCoverMob.LJJIIZI(str, c1371550lgc.LIZLLL(), c1371550lgc.LJIIJJI);
            }
            this.d.LJI((AbstractC714320RtL) layer);
        }
    }

    public final void LJI(boolean z) {
        String str;
        AbstractC714320RtL abstractC714320RtLLJ;
        AbstractC1371610lgi abstractC1371610lgi = this.e;
        if (abstractC1371610lgi != null && C1384460m1R.LJI(abstractC1371610lgi)) {
            AbstractC1371610lgi abstractC1371610lgi2 = this.e;
            String str2 = "";
            if (abstractC1371610lgi2 == null || (str = abstractC1371610lgi2.LIZ) == null) {
                str = "";
            }
            Intrinsics.checkNotNull(abstractC1371610lgi2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextTemplateLayer");
            String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(((C1371550lgc) abstractC1371610lgi2).LJIIL, 0);
            if (str3 != null) {
                str2 = str3;
            }
            LIZJ().LJIILLIIL(str, false);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (z) {
                abstractC714320RtLLJ = LJ(this, str2, string, "default", "default");
                abstractC714320RtLLJ.LIZIZ = z;
                LIZJ().LJIILIIL(abstractC714320RtLLJ);
            } else {
                abstractC714320RtLLJ = null;
            }
            LJII(abstractC714320RtLLJ);
        }
    }

    @Override // X.C1IGZ
    public final void LJJIJIL(AbstractC1371610lgi lastLayer) {
        Intrinsics.checkNotNullParameter(lastLayer, "lastLayer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayerUnselected lastLayer=");
        sb.append(lastLayer);
        C765610Tts.LIZ("EffectTextManager", StringBuilderCache.release(sb));
        LJII(null);
        if ((lastLayer instanceof AbstractC714320RtL) && LIZJ().LJIIZILJ(lastLayer.LIZ)) {
            this.d.LJIIJJI((AbstractC714320RtL) lastLayer);
        }
        NewCoverMob newCoverMob = this.d;
        String layerID = lastLayer.LIZ;
        newCoverMob.getClass();
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        newCoverMob.LIZJ.remove(layerID);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1IGZ
    public final void LLJI(AbstractC1371610lgi layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if (C1384460m1R.LJ(layer)) {
            T t2 = str;
            if (layer instanceof C1371560lgd) {
                C1371560lgd c1371560lgd = (C1371560lgd) layer;
                t2 = str;
                if (c1371560lgd != null) {
                    String str2 = c1371560lgd.LJIIL;
                    t2 = str;
                    if (str2 != null) {
                        t2 = str2;
                    }
                }
            }
            objectRef.element = t2;
        } else if (C1384460m1R.LJI(layer)) {
            T t3 = str;
            if (layer instanceof C1371550lgc) {
                C1371550lgc c1371550lgc = (C1371550lgc) layer;
                t3 = str;
                if (c1371550lgc != null) {
                    List<String> list = c1371550lgc.LJIIL;
                    t3 = str;
                    if (list != null) {
                        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                        t3 = str;
                        if (orNull != null) {
                            t3 = orNull;
                        }
                    }
                }
            }
            objectRef.element = t3;
        }
        C1395270mIs.LIZJ(0L, new ALambdaS554S0200000_29(this, (EffectTextManager) objectRef, (Ref.ObjectRef<String>) 52));
    }

    public final void LJIIIZ(String content) {
        boolean z;
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<String> mutableLiveData;
        String value;
        EffectTextViewModel effectTextViewModel2;
        MutableLiveData<String> mutableLiveData2;
        String value2;
        Intrinsics.checkNotNullParameter(content, "content");
        AbstractC1371610lgi abstractC1371610lgi = this.e;
        if (abstractC1371610lgi != null && C1384460m1R.LJ(abstractC1371610lgi)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AbstractC1371610lgi abstractC1371610lgi2 = this.e;
            Intrinsics.checkNotNull(abstractC1371610lgi2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextLayer");
            C1371560lgd c1371560lgd = (C1371560lgd) abstractC1371610lgi2;
            if (!Intrinsics.areEqual(content, c1371560lgd.LJIIL) && (effectTextViewModel2 = this.c) != null && (mutableLiveData2 = effectTextViewModel2.c) != null && (value2 = mutableLiveData2.getValue()) != null) {
                this.b.LJIILLIIL(new C1371480lgV(c1371560lgd.LIZ, new C1371500lgX(value2), null));
            }
            c1371560lgd.LJIIL = content;
            LIZJ().LJII(c1371560lgd, false);
            return;
        }
        AbstractC1371610lgi abstractC1371610lgi3 = this.e;
        if (abstractC1371610lgi3 != null && C1384460m1R.LJI(abstractC1371610lgi3)) {
            AbstractC1371610lgi abstractC1371610lgi4 = this.e;
            Intrinsics.checkNotNull(abstractC1371610lgi4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextTemplateLayer");
            C1371550lgc c1371550lgc = (C1371550lgc) abstractC1371610lgi4;
            if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull((List) c1371550lgc.LJIIL), content) && (effectTextViewModel = this.c) != null && (mutableLiveData = effectTextViewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
                this.b.LJIILLIIL(new C1371480lgV(c1371550lgc.LIZ, new C1371500lgX(value), null));
            }
            if (c1371550lgc.LJIIL.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                c1371550lgc.LJIIL = arrayList;
                arrayList.add(0, content);
                LIZJ().LJII(c1371550lgc, false);
                return;
            }
            c1371550lgc.LJIIL.set(0, content);
            LIZJ().LJII(c1371550lgc, false);
            return;
        }
        if (TextUtils.isEmpty(content)) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AbstractC714320RtL abstractC714320RtLLJ = LJ(this, content, string, "default", "default");
        LJII(abstractC714320RtLLJ);
        LIZJ().LJIILIIL(abstractC714320RtLLJ);
    }

    @Override // X.C1IGZ
    public final void LJJIJIIJIL(AbstractC1371610lgi layer, AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLayerSelected current  ");
        sb.append(layer);
        sb.append(" ,lastLayer = ");
        sb.append(abstractC1371610lgi);
        C765610Tts.LIZ("EffectTextManager", StringBuilderCache.release(sb));
        LJII(layer);
        this.d.LJIJI(layer);
        EffectTextViewModel effectTextViewModel = this.c;
        if (effectTextViewModel != null && effectTextViewModel.r) {
            effectTextViewModel.r = false;
        }
        if (layer instanceof AbstractC714320RtL) {
            NewCoverMob newCoverMob = this.d;
            String layerID = layer.LIZ;
            C714210RtA c714210RtA = new C714210RtA();
            c714210RtA.LIZ = ((AbstractC714320RtL) layer).LIZLLL();
            newCoverMob.getClass();
            Intrinsics.checkNotNullParameter(layerID, "layerID");
            newCoverMob.LIZJ.put(layerID, c714210RtA);
        }
        if (abstractC1371610lgi != null) {
            NewCoverMob newCoverMob2 = this.d;
            String layerID2 = abstractC1371610lgi.LIZ;
            newCoverMob2.getClass();
            Intrinsics.checkNotNullParameter(layerID2, "layerID");
            newCoverMob2.LIZJ.remove(layerID2);
        }
    }

    public final void LJFF(final String currentTabName, final Function1 function1, final Effect effect) {
        String str;
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(currentTabName, "currentTabName");
        AbstractC1371610lgi abstractC1371610lgi = this.e;
        final InterfaceC679930Qey interfaceC679930QeyLIZ = null;
        if (abstractC1371610lgi != null) {
            str = abstractC1371610lgi.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(LIZIZ(str), effect.getEffectId())) {
            AbstractC1371610lgi abstractC1371610lgi2 = this.e;
            if (abstractC1371610lgi2 != null && (str2 = abstractC1371610lgi2.LIZ) != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "_recent_use", false, 2, (Object) null)) {
                z = true;
            } else {
                z = false;
            }
            if (z == C1360240lON.LIZ(effect)) {
                return;
            }
        }
        this.d.LJJIJ(effect.getEffectId());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TextTemplateEffectHelper textTemplateEffectHelperLIZLLL = LIZLLL();
        textTemplateEffectHelperLIZLLL.getClass();
        final boolean zLJIJJ = textTemplateEffectHelperLIZLLL.LJIIIZ().LJIJJ(effect);
        Activity activityLIZJ = C703150RbK.LIZJ(this.a);
        if (activityLIZJ != null) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZIZ = true;
            String string = activityLIZJ.getString(R.string.__res_0x7f11717e);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = string;
            c1883160yzn.LIZLLL = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new View.OnClickListener() { // from class: X.04jw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1224504jw.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1224504jw viewOnClickListenerC1224504jw, View view) {
                    String simpleName;
                    viewOnClickListenerC1224504jw.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1224504jw.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.EffectTextManager$onClickTemplate$progressDialog$1$1$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_EffectTextManager$onClickTemplate$progressDialog$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            };
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLIZJ, 1532, creativeStyleProgressBuilder);
            if (interfaceC679930QeyLIZ != null) {
                interfaceC679930QeyLIZ.show();
            }
        }
        LIZLLL().LIZIZ(effect, new ALambdaS593S0200000_17(interfaceC679930QeyLIZ, effect, 2), new ALambdaS909S0100000_25(interfaceC679930QeyLIZ, 186), new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager$onClickTemplate$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Effect effect2, String str3, List<String> list, List<String> list2) {
                boolean z2;
                String str4;
                C1371560lgd c1371560lgd;
                String dependString = str3;
                List<String> resId = list;
                List<String> resPath = list2;
                Intrinsics.checkNotNullParameter(effect2, "<unused var>");
                Intrinsics.checkNotNullParameter(dependString, "dependString");
                Intrinsics.checkNotNullParameter(resId, "resId");
                Intrinsics.checkNotNullParameter(resPath, "resPath");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                boolean z3 = true;
                PublishTextCoverMobHelper.LIZLLL(effect.getName(), true, true);
                final EffectTextManager effectTextManager = this;
                Effect effect3 = effect;
                String str5 = currentTabName;
                final Function1<C1371550lgc, Boolean> function12 = function1;
                effectTextManager.getClass();
                String effectId = effect3.getEffectId();
                final C1371550lgc c1371550lgc = new C1371550lgc();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(effectId);
                sb.append('_');
                sb.append(UUID.randomUUID());
                c1371550lgc.LIZJ(StringBuilderCache.release(sb));
                if (C1360240lON.LIZ(effect3)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1371550lgc.LIZ);
                    sb2.append("_recent_use");
                    c1371550lgc.LIZJ(StringBuilderCache.release(sb2));
                }
                c1371550lgc.LJIILJJIL = effectId;
                c1371550lgc.LJIILL = effect3.getUnzipPath();
                c1371550lgc.LJIILLIIL = dependString;
                c1371550lgc.LIZJ = 0.5f;
                c1371550lgc.LIZLLL = 0.5f;
                c1371550lgc.LJII = "text_template";
                c1371550lgc.LJIIJ = "text_template";
                c1371550lgc.LJIIIZ = effectId;
                Intrinsics.checkNotNullParameter(str5, "<set-?>");
                c1371550lgc.LJIIJJI = str5;
                AbstractC1371610lgi abstractC1371610lgi3 = effectTextManager.e;
                if (abstractC1371610lgi3 != null) {
                    z2 = abstractC1371610lgi3.LIZIZ;
                } else {
                    z2 = false;
                }
                c1371550lgc.LIZIZ = z2;
                if (abstractC1371610lgi3 != null && !C1384460m1R.LIZIZ(abstractC1371610lgi3)) {
                    if (C1384460m1R.LJ(abstractC1371610lgi3)) {
                        if (!(abstractC1371610lgi3 instanceof C1371560lgd) || (c1371560lgd = (C1371560lgd) abstractC1371610lgi3) == null || (str4 = c1371560lgd.LJIIL) == null) {
                            str4 = "";
                        }
                        c1371550lgc.LJIIL.add(0, str4);
                    } else if (abstractC1371610lgi3 instanceof C1371550lgc) {
                        AbstractC714320RtL abstractC714320RtL = (AbstractC714320RtL) abstractC1371610lgi3;
                        if (abstractC714320RtL.LIZIZ) {
                            c1371550lgc.LJIIL.add(0, abstractC714320RtL.LIZLLL());
                        }
                    }
                    String str6 = abstractC1371610lgi3.LIZ;
                    EffectTextViewModel effectTextViewModel = effectTextManager.c;
                    if (effectTextViewModel != null) {
                        effectTextViewModel.r = true;
                    }
                    effectTextManager.LIZJ().LJIILLIIL(str6, false);
                } else {
                    z3 = false;
                }
                if (!CoverTextEditorOptimizeExperiment.LIZ()) {
                    effectTextManager.LJII(c1371550lgc);
                }
                effectTextManager.LIZJ().LJIILIIL(c1371550lgc);
                effectTextManager.b.LJFF(new C1H2L() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager$addTextTemplateLayer$1
                    @Override // X.C1H2L
                    public final void LIZ(int i, Object obj, String str7) {
                    }

                    @Override // X.C1H2L
                    public final void LIZIZ() {
                    }

                    @Override // X.C1H2L
                    public final void LJ() {
                    }

                    @Override // X.C1H2L
                    public final void LJFF() {
                    }

                    @Override // X.C1H2L
                    public final void onRenderComplete() {
                    }

                    @Override // X.C1H2L
                    public final boolean LIZJ(String layerId) {
                        Function1<C1371550lgc, Boolean> function13;
                        Intrinsics.checkNotNullParameter(layerId, "layerId");
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(effectTextManager, this, 50));
                        if (!Intrinsics.areEqual(c1371550lgc.LIZ, layerId) || (function13 = function12) == null) {
                            return false;
                        }
                        return function13.invoke(c1371550lgc).booleanValue();
                    }

                    @Override // X.C1H2L
                    public final void LIZLLL(boolean z4, NleCoverEditDraftModel nleCoverTemplateDraftModel) {
                        Intrinsics.checkNotNullParameter(nleCoverTemplateDraftModel, "nleCoverTemplateDraftModel");
                    }
                });
                if (z3) {
                    effectTextManager.LIZJ().LIZ(C1371540lgb.LIZ);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                NewCoverMob newCoverMob = this.d;
                long j = jCurrentTimeMillis;
                newCoverMob.LJJIJIIJI(jCurrentTimeMillis3 - j, jCurrentTimeMillis2 - j, effect.getEffectId(), zLJIJJ);
                return Unit.INSTANCE;
            }
        });
    }

    public EffectTextManager(Context context, ObjectContainer diContainer, InterfaceC769530U0m previewNLEImageRender, EffectTextViewModel effectTextViewModel, NewCoverMob mob) {
        MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(previewNLEImageRender, "previewNLEImageRender");
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.a = context;
        this.b = previewNLEImageRender;
        this.c = effectTextViewModel;
        this.d = mob;
        this.f = new ArrayList();
        if ((context instanceof FragmentActivity) && effectTextViewModel != null && (mutableLiveData = effectTextViewModel.e) != null) {
            mutableLiveData.observe(C0R66.LJIIIIZZ(diContainer, (ComponentActivity) context), new C857803Gr(new ALambdaS913S0100000_29(this, 499)));
        }
        LIZJ().LJIIIZ(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 668));
    }

    public static C1371560lgd LJ(EffectTextManager effectTextManager, String str, String str2, String str3, String str4) {
        C1371280lgB c1371280lgB;
        String effectId;
        Resource resource;
        String effectId2;
        MutableLiveData<Pair<C1371280lgB, Boolean>> mutableLiveData;
        Pair<C1371280lgB, Boolean> value;
        EffectTextViewModel effectTextViewModel = effectTextManager.c;
        if (effectTextViewModel == null || (mutableLiveData = effectTextViewModel.e) == null || (value = mutableLiveData.getValue()) == null || (c1371280lgB = value.getFirst()) == null) {
            c1371280lgB = new C1371280lgB();
            c1371280lgB.LJFF = 1;
            c1371280lgB.LIZJ = false;
            c1371280lgB.LJ = 0.0f;
            c1371280lgB.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(effectTextManager.a.getResources(), R.color.white);
            c1371280lgB.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(effectTextManager.a.getResources(), R.color.white);
            c1371280lgB.LIZIZ = 0;
            List<C1371380lgL> listLJI = C0T36.LJIIIIZZ().LJI();
            Intrinsics.checkNotNullExpressionValue(listLJI, "getFontList(...)");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLJI).iterator();
            while (true) {
                effectId = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C1371380lgL c1371380lgL = (C1371380lgL) next;
                Effect effect = c1371380lgL.LJIILIIL;
                if (effect != null) {
                    effectId2 = effect.getEffectId();
                } else {
                    effectId2 = null;
                }
                if (!Intrinsics.areEqual(effectId2, "1136038")) {
                    Effect effect2 = c1371380lgL.LJIILIIL;
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                    }
                    if (!Intrinsics.areEqual(effectId, "1136037")) {
                        arrayList.add(next);
                    }
                }
            }
            C1371380lgL c1371380lgL2 = (C1371380lgL) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (c1371380lgL2 != null) {
                Resource resource2 = c1371280lgB.LJII;
                if (resource2 != null) {
                    resource2.LJI(ResourceType.kResourceTypeFile);
                }
                String str5 = c1371380lgL2.LJIIJJI;
                if (str5 != null && str5.length() != 0 && (resource = c1371280lgB.LJII) != null) {
                    resource.LJFF(c1371380lgL2.LJIIJJI);
                }
                c1371280lgB.LJIIIIZZ = c1371380lgL2.LIZ;
                Effect effect3 = c1371380lgL2.LJIILIIL;
                if (effect3 != null) {
                    effectId = effect3.getEffectId();
                }
                c1371280lgB.LJIIIZ = effectId;
            }
        }
        C1371560lgd c1371560lgd = new C1371560lgd();
        if (str == null) {
            str = "";
        }
        c1371560lgd.LJIIL = str;
        c1371560lgd.LJIILIIL = 10;
        if (str2 == null) {
            str2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        }
        c1371560lgd.LIZJ(str2);
        C1371280lgB c1371280lgBLIZ = c1371280lgB.LIZ();
        Intrinsics.checkNotNullParameter(c1371280lgBLIZ, "<set-?>");
        c1371560lgd.LJIILJJIL = c1371280lgBLIZ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c1371560lgd.LJII = str3;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        c1371560lgd.LJIIJ = str4;
        c1371560lgd.LJIIJJI = "";
        return c1371560lgd;
    }
}
