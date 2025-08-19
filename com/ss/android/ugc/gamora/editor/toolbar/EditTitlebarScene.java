package com.ss.android.ugc.gamora.editor.toolbar;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.C05LI;
import X.C05LK;
import X.C05U6;
import X.C0R1K;
import X.C0R66;
import X.C0S91;
import X.C0UCM;
import X.C1473905j4;
import X.C1FJO;
import X.C677770QbU;
import X.C677780QbV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C744800T3j;
import X.InterfaceC678630Qcs;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716750RxG;
import X.RunnableC678780Qd7;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS104S0100000_17;
import Y.AOSubscribeS767S0100000_16;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class EditTitlebarScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] D;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final ObjectContainer a;
    public final TitleBarComponentConfigure b;
    public ConstraintLayout c;
    public final Lazy d;
    public EditMusicViewModel e;
    public final C680150QfK f;
    public final C680160QfL g;
    public ImageView h;
    public TextView i;
    public TextView j;
    public ViewGroup k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C744800T3j f13891m;
    public ConstraintLayout n;
    public ViewGroup o;
    public ImageView p;
    public TextView q;
    public ObjectAnimator r;
    public LottieAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f13892t;
    public final Lazy u;
    public final Map<Integer, View> v;
    public final List<Integer> w;
    public C05LI x;
    public EditToolbarHelper y;
    public final Lazy z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InterfaceC716300RwX LLJJJ() {
        return (InterfaceC716300RwX) this.A.getValue();
    }

    public final EditToolbarViewModel LLJJJIL() {
        return (EditToolbarViewModel) this.d.getValue();
    }

    public final VideoPublishEditModel LLJJL() {
        return (VideoPublishEditModel) this.f.getValue(this, D[0]);
    }

    public final ViewGroup LLJLIL() {
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mToolbarContainer");
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        EditToolbarHelper editToolbarHelper = this.y;
        if (editToolbarHelper != null) {
            editToolbarHelper.LIZ();
        }
        this.f13892t.clear();
    }

    public final boolean LLJZIJLIL() {
        Function0<Boolean> function0;
        TitleBarComponentConfigure titleBarComponentConfigure = this.b;
        if ((titleBarComponentConfigure != null && (function0 = titleBarComponentConfigure.LIZ) != null && function0.invoke().booleanValue()) || LLJJL().ktvRecordParam != null) {
            return true;
        }
        return false;
    }

    public final boolean LLL() {
        if (VideoPublishEditModelExtKt.LJJZZI(LLJJL()) && LLJJL().getOriginal() == 1) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditTitlebarScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditTitlebarScene.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        D = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean LLJJIJIL() {
        String tuningAudioOutputPath;
        if (requireActivity().getIntent().getIntExtra("draft_to_edit_from", -12) < 0) {
            return false;
        }
        KtvTuningViewModel ktvTuningViewModel = (KtvTuningViewModel) this.u.getValue();
        TuningData tuningDataLJFF = ktvTuningViewModel.c.LJFF();
        if (tuningDataLJFF == null) {
            return false;
        }
        boolean processTuningSuccess = tuningDataLJFF.getProcessTuningSuccess();
        TuningData tuningDataLJFF2 = ktvTuningViewModel.c.LJFF();
        if (tuningDataLJFF2 == null || (tuningAudioOutputPath = tuningDataLJFF2.getTuningAudioOutputPath()) == null || !processTuningSuccess || !FileUtils.LIZJ(tuningAudioOutputPath)) {
            return false;
        }
        return true;
    }

    public void LLJLLL() {
        EditToolbarHelper editToolbarHelper = this.y;
        if (editToolbarHelper != null) {
            editToolbarHelper.LIZ();
        }
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        EditToolbarHelper editToolbarHelper2 = new EditToolbarHelper(C0R66.LJIIIZ(this, (ComponentActivity) activity), LLJJJIL(), (C0UCM) this.g.getValue(this, D[1]));
        if (!this.v.isEmpty()) {
            editToolbarHelper2.LJIIIIZZ(this.v);
            editToolbarHelper2.LJ(this.v);
            editToolbarHelper2.LJI(this.v);
            View view = (View) ((LinkedHashMap) this.v).get(1);
            if (view != null) {
                editToolbarHelper2.LIZJ(this, (C677770QbU) view);
            }
            View view2 = (View) ((LinkedHashMap) this.v).get(51);
            if (view2 != null) {
                C677770QbU item = (C677770QbU) view2;
                Intrinsics.checkNotNullParameter(item, "item");
                selectNonNullSubscribe(editToolbarHelper2.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initImLivePhotoObserver$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((EditToolbarState) obj).getImLivePhotoIcon();
                    }
                }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 113));
                selectNonNullSubscribe(editToolbarHelper2.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initImLivePhotoObserver$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((EditToolbarState) obj).getImLivePhotoText();
                    }
                }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item, 114));
            }
            View view3 = (View) ((LinkedHashMap) this.v).get(9);
            if (view3 != null) {
                editToolbarHelper2.LIZIZ(this, (C677770QbU) view3);
            }
            View view4 = (View) ((LinkedHashMap) this.v).get(42);
            if (view4 != null) {
                C677770QbU item2 = (C677770QbU) view4;
                Intrinsics.checkNotNullParameter(item2, "item");
                selectNonNullSubscribe(editToolbarHelper2.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditToolbarHelper$initRedPacketTextObserver$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((EditToolbarState) obj).getRedPacketText();
                    }
                }, new SubscriptionConfig(), new ALambdaS953S0100000_16(item2, 115));
            }
        }
        if (!((ArrayList) this.w).isEmpty()) {
            editToolbarHelper2.LIZLLL(this.w);
            editToolbarHelper2.LJII(this.w);
            editToolbarHelper2.LJFF(this.w);
        }
        this.y = editToolbarHelper2;
    }

    public final void LLLFF() {
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setVisibility(0);
            imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.__res_0x7f0828c1));
            ImageView imageView2 = this.p;
            if (imageView2 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
                objectAnimatorOfFloat.setRepeatMode(1);
                objectAnimatorOfFloat.setDuration(800L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.start();
                this.r = objectAnimatorOfFloat;
            }
        }
        TextView textView = this.q;
        if (textView != null) {
            textView.setText(getResources().getText(R.string.__res_0x7f114fa8));
        }
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            viewGroup.setClickable(false);
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS767S0100000_16(this, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS44S0100100_16(System.currentTimeMillis(), this, 11), 33));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.f13892t.add(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLJLLIL() {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene.LLJLLIL():void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void LLJJIJIIJIL(boolean z) {
        int i;
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            Resources resources = getResources();
            if (z) {
                i = R.string.__res_0x7f114faa;
            } else {
                i = R.string.__res_0x7f114fa9;
            }
            C1473905j4.LIZ(viewGroup, resources.getString(i));
        }
    }

    @Override // com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (LLJZIJLIL()) {
            ((InterfaceC678630Qcs) this.B.getValue()).XO();
            if (LLJJIJIL()) {
                boolean zDl1 = ((KtvTuningViewModel) this.u.getValue()).dl1();
                LLLII(this, zDl1);
                LLJJIJIIJIL(zDl1);
            }
        }
    }

    public final void LLLIIIIL(List<C0S91> list) throws Throwable {
        View view;
        if (!VideoPublishEditModelExt.LJJIL(LLJJL())) {
            ((ArrayList) this.w).clear();
            List<Integer> list2 = this.w;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((C0S91) it.next()).LIZ));
            }
            ((ArrayList) list2).addAll(arrayList);
            LLJLLL();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (final C0S91 c0s91 : list) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            C677770QbU c677770QbULIZ = C677780QbV.LIZ(activity, c0s91.LIZJ, c0s91.LIZIZ, c0s91.LIZLLL, c0s91.LJ);
            arrayList2.add(c677770QbULIZ);
            C1473905j4.LIZIZ(c677770QbULIZ.getTextView());
            linkedHashMap.put(Integer.valueOf(c0s91.LIZ), c677770QbULIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c677770QbULIZ, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0S8r
                @Override // X.AbstractViewOnClickListenerC1395280mIt
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    EditTitlebarScene editTitlebarScene = this.f;
                    C0S91 toolBarItem = c0s91;
                    editTitlebarScene.getClass();
                    Intrinsics.checkNotNullParameter(toolBarItem, "toolBarItem");
                    editTitlebarScene.LLJJJIL().Hx0(toolBarItem.LIZ, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0, 3);
                }
            });
        }
        ((LinkedHashMap) this.v).clear();
        this.v.putAll(linkedHashMap);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LLJLIL());
        C05LI c05li = this.x;
        if (c05li != null) {
            c05li.LIZJ();
        }
        ViewGroup viewGroupLLJLIL = LLJLIL();
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        final C05LI c05li2 = new C05LI(viewGroupLLJLIL, arrayList2, activity2);
        View view2 = null;
        int i = 0;
        if (!c05li2.LIZIZ.isEmpty()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c05li2.LIZJ), R.layout.__res_0x7f0d0f4b, c05li2.LIZ, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            c05li2.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wyw);
            View view3 = c05li2.LJ;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRootView");
                view3 = null;
            }
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.is6);
            int iMin = Math.min((C05LI.LJIIJ - 1) - 1, c05li2.LIZIZ.size() - 1);
            if (iMin >= 0) {
                int i2 = 0;
                while (true) {
                    View view4 = c05li2.LIZIZ.get(i2);
                    viewGroup.addView(view4);
                    if (i2 > 0) {
                        c05li2.LIZ(view4);
                    }
                    C05U6.LIZ(view4);
                    if (i2 == iMin) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            int size = c05li2.LIZIZ.size();
            int i3 = C05LI.LJIIJ;
            if (size == i3) {
                viewGroup.addView(c05li2.LIZIZ.get(i3 - 1));
                c05li2.LIZ(c05li2.LIZIZ.get(C05LI.LJIIJ - 1));
            } else if (c05li2.LIZIZ.size() > C05LI.LJIIJ) {
                View view5 = c05li2.LJ;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarRootView");
                    view5 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0t9_res_0x7f0aaea4);
                c05li2.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                View view6 = c05li2.LJI;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS40S0100000_2(c05li2, 3926));
                }
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388613;
            ViewGroup viewGroup2 = c05li2.LIZ;
            View view7 = c05li2.LJ;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRootView");
                view7 = null;
            }
            viewGroup2.addView(view7, layoutParams);
            View view8 = c05li2.LJI;
            if (view8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, new ACListenerS40S0100000_2(c05li2, 3927));
            }
            final View view9 = c05li2.LJI;
            if (view9 != null) {
                ViewCompat.setAccessibilityDelegate(view9, new AccessibilityDelegateCompat() { // from class: X.05LL
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        if (c05li2.LJIIIZ) {
                            info.setText(view9.getResources().getString(R.string.__res_0x7f118c69));
                        } else {
                            info.setText(view9.getResources().getString(R.string.__res_0x7f118c68));
                        }
                    }
                });
            }
            C05U6.LIZ(c05li2.LJI);
        }
        if (c05li2.LIZIZ.size() > C05LI.LJIIJ) {
            View view10 = c05li2.LJ;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRootView");
                view10 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.wyw);
            View view11 = c05li2.LJ;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarRootView");
            } else {
                view2 = view11;
            }
            c05li2.LJFF = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i_s);
            List<View> list3 = c05li2.LIZIZ;
            for (View view12 : list3.subList(C05LI.LJIIJ - 1, list3.size())) {
                int i4 = i + 1;
                LinearLayout linearLayout = c05li2.LJFF;
                if (linearLayout != null) {
                    linearLayout.addView(view12);
                }
                if (i != 0) {
                    c05li2.LIZ(view12);
                }
                i = i4;
            }
        }
        c05li2.LIZLLL = new C05LK() { // from class: com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene$setTitleBarItems$3$1
            @Override // X.C05LK
            public final void LIZ() {
                CreativeMonitorExperiment.LJII("click_more_icon", new ALambdaS900S0100000_16(this.LIZ, 1207));
            }
        };
        this.x = c05li2;
        LLJLLL();
        Map<Integer, View> map = this.v;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(map);
        C05LI c05li3 = this.x;
        if (c05li3 != null && (view = c05li3.LJI) != null) {
            linkedHashMap2.put(14, view);
        }
        EditToolbarViewModel editToolbarViewModelLLJJJIL = LLJJJIL();
        editToolbarViewModelLLJJJIL.getClass();
        editToolbarViewModelLLJJJIL.setState(new ALambdaS937S0100000_53(linkedHashMap2, (Map<Integer, View>) 172));
    }

    public static void LLLII(EditTitlebarScene editTitlebarScene, boolean z) {
        ImageView imageView = editTitlebarScene.p;
        if (imageView != null) {
            TimonTransmit.android_view_View_postDelayed(imageView, new RunnableC678780Qd7(editTitlebarScene, z), 0L);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public EditTitlebarScene(ObjectContainer diContainer, TitleBarComponentConfigure titleBarComponentConfigure) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = titleBarComponentConfigure;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditToolbarViewModel.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 44));
        this.f = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.f13891m = new C744800T3j(null, 7);
        this.f13892t = new CompositeDisposable();
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(KtvTuningViewModel.class);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass2, orCreateKotlinClass2, 45));
        this.v = new LinkedHashMap();
        this.w = new ArrayList();
        this.z = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.A = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.B = GamoraAlsExtKt.LIZ(this, InterfaceC678630Qcs.class);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1160));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02e9  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 1199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de6, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        this.c = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (StoryOptimizeSwitch.LIZLLL() && getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLIZ = C1FJO.LIZ(activity, R.layout.__res_0x7f0d2de6, container);
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de6, container, false);
            }
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            this.c = (ConstraintLayout) viewLIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2de6, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            this.c = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        }
        ConstraintLayout constraintLayout = this.c;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
            return null;
        }
        return constraintLayout;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
