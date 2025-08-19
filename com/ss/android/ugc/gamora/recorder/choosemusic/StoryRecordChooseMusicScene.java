package com.ss.android.ugc.gamora.recorder.choosemusic;

import X.C0GCW;
import X.C0QLV;
import X.C0RML;
import X.C0RSX;
import X.C1072340du1;
import X.C13384055n;
import X.C1373670lk2;
import X.C1454005fr;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C680150QfK;
import X.C680170QfM;
import X.C680290QfY;
import X.C687690QrU;
import X.C689040Qtf;
import X.C690470Qvy;
import X.C690590QwA;
import X.C690600QwB;
import X.C690650QwG;
import X.C701360RWh;
import X.C701690RXo;
import X.C739390Ssg;
import X.InterfaceC1386040m3z;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.RunnableC690580Qw9;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.CustomScene;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordMusicScroll;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryRecordChooseMusicScene;
import com.ss.android.vesdk.VEUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class StoryRecordChooseMusicScene extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final ObjectContainer a;
    public final C690470Qvy b;
    public final C689040Qtf<Boolean> c;
    public final boolean d;
    public boolean e;
    public final boolean f;
    public C690600QwB g;
    public InterfaceC1386040m3z h;
    public ImageView i;
    public View j;
    public TextView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f13981m;
    public RelativeLayout n;
    public ConstraintLayout o;
    public boolean p;
    public final C680150QfK q;
    public final C680290QfY r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f13982t;
    public View u;
    public AVMusic v;
    public boolean w;
    public final RunnableC690580Qw9 x;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final View LLJJIJIL() {
        View view = this.l;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
            return null;
        }
        return view;
    }

    public final TextView LLJLIL() {
        TextView textView = this.k;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
        return null;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.q.getValue(this, y[0]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJJIJIIJIL();
        if (LLJJJIL()) {
            getShortVideoContext().U5 = true;
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        if (LLJJJIL()) {
            getShortVideoContext().U5 = false;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryRecordChooseMusicScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryRecordChooseMusicScene.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean LLJJJIL() {
        C680290QfY c680290QfY = this.r;
        KProperty<Object>[] kPropertyArr = y;
        InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) c680290QfY.getValue(this, kPropertyArr[1]);
        if (interfaceC688550Qss != null && interfaceC688550Qss.br0() != null) {
            InterfaceC688550Qss interfaceC688550Qss2 = (InterfaceC688550Qss) this.r.getValue(this, kPropertyArr[1]);
            Intrinsics.checkNotNull(interfaceC688550Qss2);
            Effect effectBr0 = interfaceC688550Qss2.br0();
            Intrinsics.checkNotNull(effectBr0);
            if (C0GCW.LIZIZ(effectBr0)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LLJJIJIIJIL() {
        View view = null;
        if (this.p) {
            View view2 = this.l;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
            } else {
                view = view2;
            }
            view.setVisibility(4);
            return;
        }
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
            imageView = null;
        }
        if (imageView.getVisibility() != 0 && LLJLIL().getVisibility() != 0) {
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
            } else {
                view = view3;
            }
            view.setVisibility(8);
            return;
        }
        View view4 = this.l;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
        } else {
            view = view4;
        }
        view.setVisibility(0);
    }

    public final void LLJJJ() {
        String musicId;
        Effect currentEffect;
        String effectId = null;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
        if (this.l != null && getSceneContext() != null) {
            View view = this.l;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                view = null;
            }
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0QiN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = this.a.l;
                    String string = null;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                        view2 = null;
                    }
                    Context sceneContext = this.a.getSceneContext();
                    if (sceneContext != null) {
                        string = sceneContext.getString(R.string.__res_0x7f115f97);
                    }
                    C1473905j4.LIZ(view2, string);
                }
            }, 1000L);
        }
        AVMusic aVMusic = this.v;
        if (aVMusic != null) {
            musicId = aVMusic.getMusicId();
        } else {
            musicId = null;
        }
        if (interfaceC688630Qt0 != null && (currentEffect = interfaceC688630Qt0.getCurrentEffect()) != null) {
            effectId = currentEffect.getEffectId();
        }
        C0RML.LIZIZ(getShortVideoContext(), musicId, effectId);
        getShortVideoContext().g = "original";
        this.b.LJIIIIZZ.LJI(Boolean.TRUE);
    }

    public final boolean LLJLLIL() {
        RecordPresetResource recordPresetResource;
        String musicIdOrNull;
        if (Intrinsics.areEqual(this.b.LJIIIIZZ.LIZLLL(), Boolean.TRUE) || (recordPresetResource = getShortVideoContext().L1) == null || !recordPresetResource.containsMusic()) {
            return false;
        }
        if (this.b.LJI.getValue() != null) {
            RecordPresetResource recordPresetResource2 = getShortVideoContext().L1;
            String musicId = null;
            if (recordPresetResource2 != null) {
                musicIdOrNull = recordPresetResource2.getMusicIdOrNull();
            } else {
                musicIdOrNull = null;
            }
            AVMusic value = this.b.LJI.getValue();
            if (value != null) {
                musicId = value.getMusicId();
            }
            if (!Intrinsics.areEqual(musicIdOrNull, musicId)) {
                return false;
            }
        }
        if (VEUtils.checkAudioFile(C2317371Fga.LJII.LJJIJ()) >= 0 || this.w) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLII() {
        /*
            r4 = this;
            com.bytedance.objectcontainer.ObjectContainer r1 = r4.a
            java.lang.Class<X.0GOi> r0 = X.InterfaceC419010GOi.class
            r3 = 0
            java.lang.Object r1 = r1.LJII(r3, r0)
            java.lang.String r0 = "this.get(ALSInternalLazy…ApiComponent::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0Qt0> r0 = X.InterfaceC688630Qt0.class
            X.0Ety r2 = r1.B41(r0)
            com.ss.android.ugc.aweme.sticker.presenter.IStickerModule r2 = (com.ss.android.ugc.aweme.sticker.presenter.IStickerModule) r2
            X.0Qvy r0 = r4.b
            X.0Qyv<java.lang.Boolean> r0 = r0.LJFF
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L86
            X.0Qvy r0 = r4.b
            X.0Qyv<com.ss.android.ugc.aweme.shortvideo.AVMusic> r0 = r0.LJI
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L38
            boolean r0 = r4.LLJLLIL()
            if (r0 == 0) goto L86
        L38:
            android.widget.TextView r0 = r4.LLJLIL()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L86
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r4.getShortVideoContext()
            if (r2 == 0) goto L52
            X.0RRo r0 = r2.B()
            if (r0 == 0) goto L52
            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = r0.getCurrentEffect()
        L52:
            boolean r0 = X.C701330RWe.LJJI(r1, r3)
            if (r0 != 0) goto L86
            r2 = 1
        L59:
            java.lang.Boolean r1 = r4.f13982t
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7c
            if (r2 == 0) goto L72
            android.view.View r0 = r4.u
            if (r0 == 0) goto L7c
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L7c
        L71:
            return
        L72:
            android.view.View r0 = r4.u
            if (r0 == 0) goto L71
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L71
        L7c:
            r4.LLLFF(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r4.f13982t = r0
            return
        L86:
            r2 = 0
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.recorder.choosemusic.StoryRecordChooseMusicScene.LLLII():void");
    }

    public final void Ki(boolean z) {
        int i;
        View view = this.l;
        if (view == null) {
            return;
        }
        if (z) {
            i = 1;
        } else {
            i = 4;
        }
        view.setImportantForAccessibility(i);
        if (!z) {
            View view2 = this.l;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                view2 = null;
            }
            view2.performAccessibilityAction(128, null);
            return;
        }
        View view3 = this.l;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
            view3 = null;
        }
        view3.performAccessibilityAction(64, null);
    }

    public final String LLJJL(AVMusic aVMusic) {
        String showInfo;
        String name = aVMusic.getName();
        if (name != null && name.length() != 0) {
            StringBuilder sb = new StringBuilder(aVMusic.getName());
            MatchedPGCSoundInfo matchedPGCSoundInfo = aVMusic.matchedPGCSoundInfo;
            if (matchedPGCSoundInfo != null) {
                showInfo = matchedPGCSoundInfo.getShowInfo();
            } else {
                showInfo = null;
            }
            if (!aVMusic.isPgc() && !TextUtils.isEmpty(showInfo)) {
                sb.append(getResources().getString(R.string.__res_0x7f111edd, showInfo));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public final void LLL(boolean z) {
        boolean z2;
        this.e = z;
        if (getShortVideoContext().W4 && getShortVideoContext().u1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && this.d) {
            ImageView imageView = this.i;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView = null;
            }
            imageView.setVisibility(8);
            LLJLIL().setVisibility(8);
            LLJJIJIIJIL();
            LLLII();
            return;
        }
        if (z && this.f) {
            LLJLIL().setVisibility(0);
        } else {
            LLJLIL().setVisibility(8);
        }
        LLJJIJIIJIL();
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0QwF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLII();
            }
        });
    }

    public final void LLLFF(boolean z) {
        RelativeLayout relativeLayout;
        int iRoundToInt;
        Context sceneContext = getSceneContext();
        if (sceneContext == null) {
            return;
        }
        boolean z2 = !z;
        int i = 0;
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ() && (relativeLayout = this.n) != null) {
            if (z2) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            C1072340du1.LIZLLL(relativeLayout, iRoundToInt);
        }
        View view = this.u;
        if (view != null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
        RelativeLayout relativeLayout2 = this.n;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackground(C1454005fr.LIZ(sceneContext, z2));
        }
    }

    public final void LLJZIJLIL(View view, String from) {
        C701360RWh c701360RWh;
        Music music;
        Intrinsics.checkNotNullParameter(from, "from");
        if (C13384055n.LIZ(view)) {
            return;
        }
        CapabilityScheduler.requestOptimizedScene(CustomScene.DY_TAB_MUSIC, 3000);
        C690650QwG c690650QwG = C690590QwA.c;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ShortVideoContext shortVideoContext = getShortVideoContext();
        c690650QwG.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (!TextUtils.isEmpty(shortVideoContext.getMusicPath()) && (c701360RWh = C701690RXo.LJ().LJFF) != null && !c701360RWh.LJFF && ((music = c701360RWh.LIZLLL) != null || c701360RWh.LJ != null)) {
            if (music != null && TextUtils.equals(c701360RWh.LJIILIIL, shortVideoContext.getMusicPath())) {
                CreativeStyleToastFactory.LIZJ(activity, C739390Ssg.LIZJ(R.string.__res_0x7f116150));
                CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new ALambdaS900S0100000_16(c701360RWh, 1241));
            }
            if (c701360RWh.LIZLLL != null && !TextUtils.equals(c701360RWh.LJIILIIL, shortVideoContext.getMusicPath())) {
                c701360RWh.LJFF = true;
            }
            if (c701360RWh.LJ != null && TextUtils.equals(c701360RWh.LJIILIIL, shortVideoContext.getMusicPath())) {
                CreativeStyleToastFactory.LIZJ(activity, C739390Ssg.LIZJ(R.string.__res_0x7f116150));
                CreativeMonitorExperiment.LJII("show_task_activity_warn_toast", new ALambdaS900S0100000_16(c701360RWh, 1242));
            }
            if (c701360RWh.LJ != null && !TextUtils.equals(c701360RWh.LJIILIIL, shortVideoContext.getMusicPath())) {
                c701360RWh.LJFF = true;
            }
        }
        this.b.LJIIJJI.LJI(from);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.wcp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.l = viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.f13981m = viewRequireViewById2;
        this.n = (RelativeLayout) findViewById(R.id.wa3);
        this.o = (ConstraintLayout) findViewById(R.id._39a_res_0x7f0ac3ed);
        this.u = findViewById(R.id.mut);
        View viewRequireViewById3 = requireViewById(R.id.mqo);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.i = (ImageView) viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.mqq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.j = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id._1xi_res_0x7f0ab575);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById5;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.k = textView;
        requireViewById(R.id.yqo);
        ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
        View view2 = null;
        if (!StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
            LLJLIL().setEllipsize(TextUtils.TruncateAt.END);
        } else {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.o);
            RelativeLayout relativeLayout = this.n;
            if (relativeLayout != null) {
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, marginLayoutParams);
                constraintSet.setHorizontalChainStyle(relativeLayout.getId(), 1);
                constraintSet.LJII(relativeLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 106, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.LJFF(relativeLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.applyTo(this.o);
            }
            View view3 = this.f13981m;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
                view3 = null;
            }
            view3.setVisibility(8);
            LLJLIL().setHorizontalFadingEdgeEnabled(true);
            LLJLIL().setFadingEdgeLength(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        this.c.observe(this, new AObjectS286S0100000_16(this, 664));
        this.b.LJIIIZ.observe(this, new AObjectS286S0100000_16(this, 665));
        this.b.LJIIJ.observe(this, new AObjectS286S0100000_16(this, 666));
        this.b.LJFF.observe(this, new AObjectS286S0100000_16(this, 667));
        this.b.LJIIL.observe(this, new AObjectS286S0100000_16(this, 668));
        this.b.LJI.observe(this, new AObjectS350S0200000_16(iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin, this, 70));
        this.b.LJII.observe(this, new AObjectS286S0100000_16(this, 669));
        this.b.LJ.observe(this, new AObjectS286S0100000_16(this, 661));
        this.b.LIZIZ.observe(this, new AObjectS286S0100000_16(this, 662));
        this.b.LIZJ.observe(this, new AObjectS286S0100000_16(this, 663));
        if (getShortVideoContext().W4 && getShortVideoContext().u1) {
            LLL(false);
        }
        View view4 = this.u;
        if (view4 != null) {
            C1373670lk2.LIZLLL(view4, new ALambdaS847S0100000_16(this, 1206));
        }
        ViewCompat.setAccessibilityDelegate(LLJLIL(), new AccessibilityDelegateCompat() { // from class: X.0RIV
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                if (!TextUtils.isEmpty(this.a.LLJLIL().getText())) {
                    host.setContentDescription(this.a.LLJLIL().getText());
                }
                View view5 = this.a.u;
                if (view5 != null && view5.getVisibility() == 0) {
                    info.setTraversalBefore(this.a.u);
                }
                host.setSelected(false);
            }
        });
        final View view5 = this.u;
        if (view5 != null) {
            ViewCompat.setAccessibilityDelegate(view5, new AccessibilityDelegateCompat(this) { // from class: X.0RIX
                public final /* synthetic */ StoryRecordChooseMusicScene b;

                {
                    this.b = this;
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setContentDescription(view5.getContext().getString(R.string.__res_0x7f11230c));
                    info.setClassName(Button.class.getName());
                    info.setTraversalAfter(this.b.LLJLIL());
                }
            });
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            View view6 = this.l;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
            } else {
                view2 = view6;
            }
            c0rsxLJJLIIIJLJLI.zoomView(view2, true);
        }
    }

    public static boolean LLJLLL(float f, float f2, View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i;
        int measuredHeight = view.getMeasuredHeight() + i2;
        if (f2 < i2 || f2 > measuredHeight || f < i || f > measuredWidth) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            return C687690QrU.LIZIZ(R.layout.__res_0x7f0d35ac, activityRequireActivity);
        }
        if ((requireActivity() instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentCallbacks2RequireActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
            return ((C0QLV) componentCallbacks2RequireActivity).getInflater().LIZ(R.layout.__res_0x7f0d35ac);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d35ac, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Qw9] */
    public StoryRecordChooseMusicScene(ObjectContainer diContainer, C690470Qvy states, C689040Qtf<Boolean> enableTopMarginEvent, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(enableTopMarginEvent, "enableTopMarginEvent");
        this.a = diContainer;
        this.b = states;
        this.c = enableTopMarginEvent;
        this.d = z;
        this.f = true;
        this.q = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.r = new C680290QfY(diContainer);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1207));
        this.x = new Runnable() { // from class: X.0Qw9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C690600QwB c690600QwB;
                int iLJ;
                int measuredWidth;
                if (this.a.getActivity() != null) {
                    Activity activity = this.a.getActivity();
                    if ((activity == null || !activity.isFinishing()) && !this.a.getShortVideoContext().LJJIJIIJIL() && this.a.getShortVideoContext().U5 && (c690600QwB = this.a.g) != null) {
                        if (c690600QwB.LIZJ == null) {
                            c690600QwB.LIZJ = ((C694390R5m) C0R63.LIZLLL(c690600QwB.LIZIZ, c690600QwB.LIZ, null).get(C694390R5m.class)).a;
                        }
                        ShortVideoContext shortVideoContext = c690600QwB.LIZJ;
                        if (shortVideoContext != null) {
                            int i = shortVideoContext.x2;
                            if (i == 15 || i == 10 || i == 14 || i == 11) {
                                StoryRecordChooseMusicScene storyRecordChooseMusicScene = this.a;
                                int[] iArr = new int[2];
                                View view = storyRecordChooseMusicScene.l;
                                View view2 = null;
                                if (view == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                                    view = null;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                                int i2 = iArr[0];
                                View view3 = storyRecordChooseMusicScene.l;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                                    view3 = null;
                                }
                                int measuredWidth2 = view3.getMeasuredWidth();
                                InterfaceC1386040m3z interfaceC1386040m3z = storyRecordChooseMusicScene.h;
                                if (interfaceC1386040m3z != null) {
                                    iLJ = interfaceC1386040m3z.LJ();
                                } else {
                                    iLJ = 0;
                                }
                                int i3 = i2 + ((measuredWidth2 - iLJ) / 2);
                                int i4 = iArr[1];
                                View view4 = storyRecordChooseMusicScene.l;
                                if (view4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                                    view4 = null;
                                }
                                int measuredHeight = i4 + view4.getMeasuredHeight();
                                InterfaceC1386040m3z interfaceC1386040m3z2 = storyRecordChooseMusicScene.h;
                                if (interfaceC1386040m3z2 != null) {
                                    measuredWidth = interfaceC1386040m3z2.getMeasuredWidth();
                                } else {
                                    measuredWidth = 0;
                                }
                                Pair pair = new Pair(80, new int[]{i3, measuredHeight, measuredWidth / 2});
                                StoryRecordChooseMusicScene storyRecordChooseMusicScene2 = this.a;
                                InterfaceC1386040m3z interfaceC1386040m3z3 = storyRecordChooseMusicScene2.h;
                                if (interfaceC1386040m3z3 == null) {
                                    return;
                                }
                                View view5 = storyRecordChooseMusicScene2.l;
                                if (view5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
                                } else {
                                    view2 = view5;
                                }
                                interfaceC1386040m3z3.LJIILJJIL(((int[]) pair.getSecond())[2], ((Number) pair.getFirst()).intValue(), ((int[]) pair.getSecond())[0], ((int[]) pair.getSecond())[1], view2);
                            }
                        }
                    }
                }
            }
        };
    }
}
