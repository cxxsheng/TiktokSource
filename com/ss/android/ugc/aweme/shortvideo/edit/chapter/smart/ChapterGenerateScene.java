package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.AbstractC2274651Dts;
import X.AbstractC770800U5j;
import X.C1115310f1K;
import X.C1373670lk2;
import X.C1897920zNb;
import X.C19UD;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C548050LUq;
import X.C680150QfK;
import X.C680170QfM;
import X.C763960TrD;
import X.InterfaceC1897690zNE;
import X.InterfaceC428000Gjb;
import X.InterfaceC763910Tr8;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS559S0100000_37;
import Y.ACListenerS55S0100000_18;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.CircleProgressDrawable;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterGenerateScene extends AbstractC770800U5j implements InterfaceC763910Tr8 {
    public static final /* synthetic */ KProperty<Object>[] B;
    public int A;
    public final AbstractC2274651Dts b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public View h;
    public View i;
    public View j;
    public TextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f12421m;
    public TextView n;
    public TextView o;
    public Button p;
    public Button q;
    public Button r;
    public CircleProgressDrawable s;

    /* renamed from: t, reason: collision with root package name */
    public DmtSettingSwitch f12422t;
    public TextView u;
    public ChapterNonBlock2StepView v;
    public ChapterNonBlock2StepView w;
    public ChapterNonBlock2StepView x;
    public boolean y;
    public InterfaceC428000Gjb z;

    public static boolean LLL() {
        if (!SyncSmartChapterNonBlockExperiment.LIZLLL() && !SyncSmartChapterNonBlockExperiment.LJ()) {
            return false;
        }
        return true;
    }

    public final InterfaceC1897690zNE LLJJIJIL() {
        return (InterfaceC1897690zNE) this.d.getValue(this, B[1]);
    }

    public final ChapterMob LLJJJ() {
        return (ChapterMob) this.g.getValue(this, B[4]);
    }

    public final IChapterEditData LLJJJIL() {
        return (IChapterEditData) this.f.getValue(this, B[3]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        DmtSettingSwitch dmtSettingSwitch = this.f12422t;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setChecked(LLJJL());
        }
    }

    public final void Ck1() {
        LLJJJIL().getPublishModel().setChapterRecommendSource(null);
        LLJJJIL().getPublishModel().setRecommendChapterApplyStatus(null);
    }

    public final void LLJLIL() {
        C1115310f1K.LIZ("ChapterGenerateScene", "hideGenerateScene");
        InterfaceC428000Gjb interfaceC428000Gjb = this.z;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        AbstractC2274651Dts abstractC2274651Dts = this.b;
        if ((abstractC2274651Dts instanceof AbstractC2274651Dts) && abstractC2274651Dts != null) {
            abstractC2274651Dts.hide(this, R.anim.bottom_out);
        }
    }

    public final void LLLIIIIL() {
        View view = this.i;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View view2 = this.j;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        View view3 = this.h;
        if (view3 != null) {
            ViewExtensionsKt.LJIIIIZZ(view3);
        }
    }

    public final void LLJLLL() {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zsi);
        if (viewStub != null) {
            viewStub.inflate();
        }
        this.h = findViewById(R.id.zsh);
        Button button = (Button) findViewById(R.id.cid);
        this.p = button;
        if (button != null) {
            C1373670lk2.LIZLLL(button, new ALambdaS847S0100000_16(this, 467));
        }
    }

    public final void LLJZIJLIL() {
        this.k = (TextView) findViewById(R.id._2b__res_0x7f0ab864);
        this.l = (ImageView) findViewById(R.id.m3u);
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        CircleProgressDrawable circleProgressDrawable = new CircleProgressDrawable(contextRequireSceneContext);
        this.s = circleProgressDrawable;
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setImageDrawable(circleProgressDrawable);
        }
        CircleProgressDrawable circleProgressDrawable2 = this.s;
        if (circleProgressDrawable2 != null) {
            circleProgressDrawable2.setProgress(0);
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setText("0%");
        }
    }

    @Override // X.InterfaceC763910Tr8
    public final boolean onBackPressed() {
        if (this.b.isAdded(this) && this.b.isShowing(this) && this.y) {
            if (SmartChapterConfigSettings.LIZ()) {
                LLJJJIL().getPublishModel().setChapterRecommendSource(null);
                LLLIIL(true);
                return true;
            }
            LLLIIL(true);
            return true;
        }
        if (!this.y) {
            C548050LUq c548050LUq = GenerateSmartChapterWithFlowHelper.LJJIIJ;
            C548050LUq.LIZ();
            return false;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterGenerateScene.class, "backPressProcessorManager", "getBackPressProcessorManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/BackPressProcessorManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterGenerateScene.class, "chapterEditApiComponent", "getChapterEditApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/edit/ChapterEditApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterGenerateScene.class, "naviComponent", "getNaviComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterGenerateScene.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterGenerateScene.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl5);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final boolean LLJJL() {
        Integer recommendChapterApplyStatus;
        if (LLJJJIL().getPublishModel().getRecommendChapterApplyStatus() != null && ((recommendChapterApplyStatus = LLJJJIL().getPublishModel().getRecommendChapterApplyStatus()) == null || recommendChapterApplyStatus.intValue() != -1)) {
            Integer recommendChapterApplyStatus2 = LLJJJIL().getPublishModel().getRecommendChapterApplyStatus();
            if (recommendChapterApplyStatus2 != null && recommendChapterApplyStatus2.intValue() == 1) {
                return true;
            }
            return false;
        }
        C19UD.LIZ.getClass();
        return C19UD.LIZ();
    }

    public final void LLJLLIL() {
        C19UD.LIZ.getClass();
        if (!C19UD.LIZLLL()) {
            return;
        }
        View viewFindViewById = findViewById(R.id.bw6);
        if (viewFindViewById != null) {
            ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
        }
        View viewFindViewById2 = findViewById(R.id._1qj_res_0x7f0ab45c);
        if (viewFindViewById2 != null) {
            ViewExtensionsKt.LJIIIIZZ(viewFindViewById2);
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id.znh);
        this.f12422t = dmtSettingSwitch;
        if (dmtSettingSwitch != null) {
            ViewExtensionsKt.LJIIIIZZ(dmtSettingSwitch);
        }
        DmtSettingSwitch dmtSettingSwitch2 = this.f12422t;
        if (dmtSettingSwitch2 != null) {
            dmtSettingSwitch2.setChecked(LLJJL());
        }
        DmtSettingSwitch dmtSettingSwitch3 = this.f12422t;
        if (dmtSettingSwitch3 != null) {
            dmtSettingSwitch3.u = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtSettingSwitch3, new ACListenerS55S0100000_18(dmtSettingSwitch3, 29));
        }
        DmtSettingSwitch dmtSettingSwitch4 = this.f12422t;
        if (dmtSettingSwitch4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtSettingSwitch4, new ACListenerS40S0100000_2(this, 3904));
        }
        LLJJJ().LJJI(true);
    }

    public final void LLLFF() {
        if (!this.b.isAdded(this) || !this.b.isShowing(this)) {
            C1115310f1K.LIZ("ChapterGenerateScene", "show error 1");
            LLLIILIL("fail_retry");
        }
        View view = this.i;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        View view2 = this.j;
        if (view2 != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        View view3 = this.h;
        if (view3 != null) {
            ViewExtensionsKt.makeGone(view3);
        }
        this.y = false;
        InterfaceC428000Gjb interfaceC428000Gjb = this.z;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        LLLILZ(0);
        Ck1();
    }

    public final void LLLII() {
        if (!this.b.isAdded(this) || !this.b.isShowing(this)) {
            C1115310f1K.LIZ("ChapterGenerateScene", "show error 2");
            LLLIILIL("fail_add");
        }
        View view = this.i;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        View view2 = this.j;
        if (view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
        View view3 = this.h;
        if (view3 != null) {
            ViewExtensionsKt.makeGone(view3);
        }
        this.y = false;
        InterfaceC428000Gjb interfaceC428000Gjb = this.z;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        LLLILZ(0);
        Ck1();
    }

    public final void LLLIILIL(String popupType) {
        String str;
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        C1115310f1K.LIZ("ChapterGenerateScene", "showGenerateScene");
        ChapterMob chapterMobLLJJJ = LLJJJ();
        C19UD.LIZ.getClass();
        if (C19UD.LIZLLL()) {
            if (LLJJL()) {
                str = "on";
            } else {
                str = "off";
            }
        } else {
            str = "";
        }
        chapterMobLLJJJ.LJJIII(popupType, str, true);
        if (!this.b.isAdded(this)) {
            this.b.add(R.id.b3p, this, "generateSceneTag", R.anim.bottom_in);
        } else {
            if (this.b.isShowing(this)) {
                return;
            }
            this.b.show(this, R.anim.bottom_in);
        }
    }

    public final void LLLILZ(int i) {
        String string;
        if (SyncSmartChapterNonBlockExperiment.LIZIZ()) {
            CircleProgressDrawable circleProgressDrawable = this.s;
            if (circleProgressDrawable != null) {
                circleProgressDrawable.setProgress(i);
            }
            TextView textView = this.k;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (SyncSmartChapterNonBlockExperiment.LIZLLL()) {
            CircleProgressDrawable circleProgressDrawable2 = this.s;
            if (circleProgressDrawable2 != null) {
                circleProgressDrawable2.setProgress(i);
            }
            TextView textView2 = this.k;
            if (textView2 == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i);
            sb2.append('%');
            textView2.setText(StringBuilderCache.release(sb2));
            return;
        }
        if (!SyncSmartChapterNonBlockExperiment.LJ()) {
            return;
        }
        CircleProgressDrawable circleProgressDrawable3 = this.s;
        if (circleProgressDrawable3 != null) {
            circleProgressDrawable3.setProgress(i);
        }
        TextView textView3 = this.u;
        if (textView3 == null) {
            return;
        }
        Activity activity = getActivity();
        if (activity != null) {
            string = activity.getString(R.string.__res_0x7f1111c4, String.valueOf(i));
        } else {
            string = null;
        }
        textView3.setText(string);
    }

    public final void LLJJIJIIJIL(boolean z) {
        String str;
        Boolean boolValueOf;
        Integer num;
        Boolean boolValueOf2 = null;
        if (SyncSmartChapterNonBlockExperiment.LIZJ()) {
            C19UD.LIZ.getClass();
            if (C19UD.LIZLLL()) {
                PublishModel publishModel = LLJJJIL().getPublishModel();
                DmtSettingSwitch dmtSettingSwitch = this.f12422t;
                if (dmtSettingSwitch != null) {
                    boolValueOf = Boolean.valueOf(dmtSettingSwitch.isChecked());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    num = 1;
                } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    num = 0;
                } else {
                    num = null;
                }
                publishModel.setRecommendChapterApplyStatus(num);
            }
        }
        LLJJJIL().getPublishModel().setChapterRecommendSource(1);
        if (SyncSmartChapterNonBlockExperiment.LIZIZ()) {
            LLJJIJIL().ZE(false);
        }
        ChapterMob chapterMobLLJJJ = LLJJJ();
        if (z) {
            str = "continue";
        } else {
            str = "confirm";
        }
        DmtSettingSwitch dmtSettingSwitch2 = this.f12422t;
        if (dmtSettingSwitch2 != null) {
            boolValueOf2 = Boolean.valueOf(dmtSettingSwitch2.isChecked());
        }
        chapterMobLLJJJ.LJJII(str, boolValueOf2, true, false);
        ((C1897920zNb) this.e.getValue(this, B[2])).LLLIIIL();
    }

    public final void LLLIIL(boolean z) {
        Boolean boolValueOf;
        int i;
        int i2;
        int i3;
        ChapterMob chapterMobLLJJJ = LLJJJ();
        DmtSettingSwitch dmtSettingSwitch = this.f12422t;
        if (dmtSettingSwitch != null) {
            boolValueOf = Boolean.valueOf(dmtSettingSwitch.isChecked());
        } else {
            boolValueOf = null;
        }
        chapterMobLLJJJ.LJJII("cancel", boolValueOf, true, z);
        if (LLL()) {
            i = R.string.__res_0x7f1111b0;
        } else {
            i = R.string.__res_0x7f1111af;
        }
        if (LLL()) {
            i2 = R.string.__res_0x7f1111ae;
        } else {
            i2 = R.string.__res_0x7f111e60;
        }
        if (LLL()) {
            i3 = R.string.__res_0x7f1111ad;
        } else {
            i3 = R.string.__res_0x7f110cca;
        }
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        C1DRD c1drd = new C1DRD();
        String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1111b1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = C2268221DjV.LIZIZ().getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = C2268221DjV.LIZIZ().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = C2268221DjV.LIZIZ().getString(i3);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string;
        c2260271DSc.LIZ = string2;
        c1drd.LIZIZ(string3, new ACListenerS559S0100000_37(this, 2));
        c1drd.LIZ(string4, new DialogInterface.OnClickListener() { // from class: X.0zNr
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
            }
        });
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(contextRequireSceneContext, 1906, c1drd);
        this.z = interfaceC428000GjbLIZ;
        if (interfaceC428000GjbLIZ != null) {
            interfaceC428000GjbLIZ.show();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterGenerateScene(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = parentScene;
        this.c = C680170QfM.LIZ(this.a, C763960TrD.class);
        this.d = C680170QfM.LIZ(this.a, InterfaceC1897690zNE.class);
        this.e = C680170QfM.LIZ(this.a, C1897920zNb.class);
        this.f = C680170QfM.LIZ(this.a, IChapterEditData.class);
        this.g = C680170QfM.LIZ(this.a, ChapterMob.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!SmartChapterConfigSettings.LIZ()) {
            LLJLLL();
        } else if (SyncSmartChapterNonBlockExperiment.LIZIZ()) {
            LLJLLL();
            Button button = this.p;
            if (button != null) {
                ViewExtensionsKt.makeGone(button);
            }
            this.o = (TextView) findViewById(R.id._2_i_res_0x7f0abe46);
            TextView textView = (TextView) findViewById(R.id._2b7_res_0x7f0ab860);
            View viewFindViewById = findViewById(R.id.cig);
            View viewFindViewById2 = findViewById(R.id._2b8_res_0x7f0ab861);
            if (viewFindViewById2 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewFindViewById2);
            }
            if (viewFindViewById != null) {
                ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
                C1373670lk2.LIZLLL(viewFindViewById, new ALambdaS868S0100000_37(this, 385));
            }
            TextView textView2 = this.o;
            if (textView2 != null) {
                ViewExtensionsKt.LJIIIIZZ(textView2);
                C1373670lk2.LIZLLL(textView2, new ALambdaS847S0100000_16(this, 466));
            }
            if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f1111bc));
            }
            LLJZIJLIL();
        } else if (SyncSmartChapterNonBlockExperiment.LIZLLL()) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zse);
            if (viewStub != null) {
                viewStub.inflate();
            }
            this.h = findViewById(R.id.zsd);
            this.f12421m = (TextView) findViewById(R.id._2b__res_0x7f0ab865);
            this.n = (TextView) findViewById(R.id._2b__res_0x7f0ab866);
            View viewFindViewById3 = findViewById(R.id.cgq);
            if (viewFindViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 3906));
            }
            TextView textView3 = (TextView) findViewById(R.id._2_i_res_0x7f0abe46);
            this.o = textView3;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS53S0100000_16(this, 105));
            }
            LLJZIJLIL();
            LLJLLIL();
        } else if (SyncSmartChapterNonBlockExperiment.LJ()) {
            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zsg);
            if (viewStub2 != null) {
                viewStub2.inflate();
            }
            this.h = findViewById(R.id.zsf);
            TextView textView4 = (TextView) findViewById(R.id._3c4_res_0x7f0abed4);
            this.u = textView4;
            if (textView4 != null) {
                textView4.setText(getString(R.string.__res_0x7f1111c4, "0"));
            }
            this.v = (ChapterNonBlock2StepView) findViewById(R.id.ddq);
            this.w = (ChapterNonBlock2StepView) findViewById(R.id.ddr);
            this.x = (ChapterNonBlock2StepView) findViewById(R.id.dds);
            ChapterNonBlock2StepView chapterNonBlock2StepView = this.v;
            if (chapterNonBlock2StepView != null) {
                chapterNonBlock2StepView.d = false;
                chapterNonBlock2StepView.e = true;
                chapterNonBlock2StepView.invalidate();
                chapterNonBlock2StepView.setCenterText(ProfileManager.VERSION);
                String string = getString(R.string.__res_0x7f1111c1);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                chapterNonBlock2StepView.setBottomText(string);
            }
            ChapterNonBlock2StepView chapterNonBlock2StepView2 = this.w;
            if (chapterNonBlock2StepView2 != null) {
                chapterNonBlock2StepView2.d = true;
                chapterNonBlock2StepView2.e = true;
                chapterNonBlock2StepView2.invalidate();
                chapterNonBlock2StepView2.setCenterText("2");
                String string2 = getString(R.string.__res_0x7f1111c2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                chapterNonBlock2StepView2.setBottomText(string2);
            }
            ChapterNonBlock2StepView chapterNonBlock2StepView3 = this.x;
            if (chapterNonBlock2StepView3 != null) {
                chapterNonBlock2StepView3.d = true;
                chapterNonBlock2StepView3.e = false;
                chapterNonBlock2StepView3.invalidate();
                chapterNonBlock2StepView3.setCenterText("3");
                String string3 = getString(R.string.__res_0x7f1111c3);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                chapterNonBlock2StepView3.setBottomText(string3);
            }
            View viewFindViewById4 = findViewById(R.id.cgq);
            if (viewFindViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 3907));
            }
            TextView textView5 = (TextView) findViewById(R.id._2_i_res_0x7f0abe46);
            this.o = textView5;
            if (textView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS53S0100000_16(this, 106));
            }
            this.o = (TextView) findViewById(R.id._2_i_res_0x7f0abe46);
            LLJLLIL();
        }
        this.i = findViewById(R.id.piz);
        this.q = (Button) findViewById(R.id.cif);
        this.r = (Button) findViewById(R.id.cih);
        Button button2 = this.q;
        if (button2 != null) {
            C1373670lk2.LIZLLL(button2, new ALambdaS868S0100000_37(this, 386));
        }
        Button button3 = this.r;
        if (button3 != null) {
            C1373670lk2.LIZLLL(button3, new ALambdaS868S0100000_37(this, 387));
        }
        this.j = findViewById(R.id.piy);
        View viewFindViewById5 = findViewById(R.id.cib);
        if (viewFindViewById5 != null) {
            C1373670lk2.LIZLLL(viewFindViewById5, new ALambdaS868S0100000_37(this, 388));
        }
        ((C763960TrD) this.c.getValue(this, B[0])).LIZ(this);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0193, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
