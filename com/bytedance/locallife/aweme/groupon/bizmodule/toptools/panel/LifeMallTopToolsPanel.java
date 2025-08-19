package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel;

import X.C1000490c28;
import X.C1000820c2f;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1008860cFd;
import X.C1009520cGh;
import X.C1009660cGv;
import X.C1111104Gc;
import X.C1306204x7;
import X.C1468805iF;
import X.C1B2O;
import X.C2227308hI;
import X.C547560LSt;
import X.C635702Tg;
import X.C840900Ws1;
import X.C978300bSL;
import X.C978910bTK;
import X.C978920bTL;
import X.C981170bWy;
import X.C984000bbX;
import X.C984150bbm;
import X.C984160bbn;
import X.C987240bgl;
import X.C987290bgq;
import X.C997300bwz;
import X.InterfaceC1256204p3;
import X.InterfaceC981300bXB;
import X.InterfaceC983780bbB;
import Y.ACListenerS1S0201000_2;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS629S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basic.ui.RoundLinearLayout;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.PanelItemStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel.LifeMallTopToolsPanel;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel.tagview.LifeMallTopToolsPanelTagListView;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCollectListLargeModeExp;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class LifeMallTopToolsPanel extends DialogFragment implements InterfaceC1256204p3 {
    public static final C987240bgl Companion = new Object() { // from class: X.0bgl
    };
    public Animator currentAnimator;
    public boolean dismissed;
    public FrameLayout maskView;
    public NearbyPageType pageType;
    public RoundLinearLayout panelContentContainer;
    public FrameLayout rootView;
    public Rect targetOnScreen;
    public String targetShowName;
    public int topOffset;
    public C984000bbX topToolsViewModel;
    public boolean isFirstBind = true;
    public int curFoldStatus = IFoldCommonServiceDelegate.INSTANCE.getFoldStatusV2();

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1209a3;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Animator animator;
        super.onDestroy();
        Animator animator2 = this.currentAnimator;
        if (animator2 != null && animator2.isRunning() && (animator = this.currentAnimator) != null) {
            animator.cancel();
        }
        this.currentAnimator = null;
    }

    private final void startShowAnimate() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.maskView;
        if (frameLayout != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat);
        }
        RoundLinearLayout roundLinearLayout = this.panelContentContainer;
        if (roundLinearLayout != null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(roundLinearLayout, "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(roundLinearLayout, "translationY", -36.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(333L);
        animatorSet.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0bgn
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.currentAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                MutableLiveData<Integer> mutableLiveData;
                Intrinsics.checkNotNullParameter(animation, "animation");
                RoundLinearLayout roundLinearLayout2 = this.a.panelContentContainer;
                if (roundLinearLayout2 != null) {
                    roundLinearLayout2.setTranslationY(0.0f);
                }
                FrameLayout frameLayout2 = this.a.maskView;
                if (frameLayout2 != null) {
                    frameLayout2.setAlpha(1.0f);
                }
                C984000bbX c984000bbX = this.a.topToolsViewModel;
                if (c984000bbX != null && (mutableLiveData = c984000bbX.d) != null) {
                    C635702Tg.LIZ(mutableLiveData, 2);
                }
                this.a.currentAnimator = null;
            }
        });
        animatorSet.playTogether(arrayList);
        animatorSet.start();
        this.currentAnimator = animatorSet;
    }

    private final void initArguments(Bundle bundle) {
        this.pageType = (NearbyPageType) bundle.getParcelable("key_page_type");
        this.targetShowName = bundle.getString("key_show_name");
        this.topOffset = bundle.getInt("key_top_offset_in_window");
        this.targetOnScreen = (Rect) bundle.getParcelable("key_target_location_on_screen");
    }

    private final void initView(View view) {
        this.rootView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifj);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i3x);
        this.maskView = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1142));
        }
        this.panelContentContainer = (RoundLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pnw);
    }

    @Subscribe
    public final void onConfigurationChange(C1000820c2f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1000490c28.LIZJ()) {
            if (NearbyUtils.LIZIZ()) {
                close(false);
                return;
            }
            int foldStatusV2 = IFoldCommonServiceDelegate.INSTANCE.getFoldStatusV2();
            if (foldStatusV2 != this.curFoldStatus) {
                this.curFoldStatus = foldStatusV2;
            } else {
                close(false);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        C1B2O fragment;
        Object objCreateFailure;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            initArguments(arguments);
        }
        NearbyPageType nearbyPageType = this.pageType;
        if (nearbyPageType != null && (interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType)) != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            Object obj = null;
            if (C978920bTL.LIZJ(fragment)) {
                try {
                    objCreateFailure = C978300bSL.LIZ(fragment);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.pa.lif60", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                this.topToolsViewModel = (C984000bbX) obj;
            }
        }
        C984000bbX c984000bbX = this.topToolsViewModel;
        if (c984000bbX != null && (mutableLiveData = c984000bbX.d) != null) {
            C635702Tg.LIZ(mutableLiveData, 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = C840900Ws1.LIZIZ() - this.topOffset;
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 262144, 262144);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new ATListenerS629S0100000_23(this, 2));
        }
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0bgp
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() != 4) {
                    return false;
                }
                this.a.close(true);
                return true;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        NearbyC2BaseFragment nearbyC2BaseFragment;
        InterfaceC981300bXB interfaceC981300bXB;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Animator animator;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Animator animator2 = this.currentAnimator;
        if (animator2 != null && animator2.isRunning() && (animator = this.currentAnimator) != null) {
            animator.cancel();
        }
        C1B2O fragment = null;
        this.currentAnimator = null;
        C984000bbX c984000bbX = this.topToolsViewModel;
        if (c984000bbX != null && (mutableLiveData2 = c984000bbX.d) != null) {
            C635702Tg.LIZ(mutableLiveData2, 4);
        }
        C984000bbX c984000bbX2 = this.topToolsViewModel;
        if (c984000bbX2 != null && (mutableLiveData = c984000bbX2.d) != null) {
            C635702Tg.LIZ(mutableLiveData, -1);
        }
        NearbyPageType nearbyPageType = this.pageType;
        if (nearbyPageType != null && (interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType)) != null) {
            fragment = interfaceC983780bbBLIZ.getFragment();
        }
        if ((fragment instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment) != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
            interfaceC981300bXB.ND0(false);
        }
        C1009660cGv.LIZJ(this);
    }

    public final void bindData(List<PanelItemStruct> list) {
        Context context;
        int i;
        Object next;
        UrlModel image;
        RoundLinearLayout roundLinearLayout = this.panelContentContainer;
        if (roundLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(roundLinearLayout);
        }
        if (list == null || list.isEmpty() || (context = getContext()) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PanelItemStruct data = (PanelItemStruct) obj;
            C1468805iF c1468805iF = new C1468805iF(context);
            boolean z = true;
            if (i2 != list.size() - 1) {
                z = false;
            }
            Intrinsics.checkNotNullParameter(data, "data");
            List<EntranceConfig> entranceConfigList = data.getEntranceConfigList();
            if (entranceConfigList != null) {
                Iterator<T> it = entranceConfigList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((EntranceConfig) next).getImageMode(), "black")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                EntranceConfig entranceConfig = (EntranceConfig) next;
                if (entranceConfig != null && (image = entranceConfig.getImage()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(image));
                    lightenImageRequestBuilderLoad.into(c1468805iF.a);
                    lightenImageRequestBuilderLoad.display();
                }
            }
            if (GrouponCollectListLargeModeExp.LIZ()) {
                SmartImageView smartImageView = c1468805iF.a;
                if (smartImageView != null) {
                    C1111104Gc.LIZ(20, 20, smartImageView);
                }
                DuxTextView duxTextView = c1468805iF.b;
                if (duxTextView != null) {
                    C1111104Gc.LIZJ(duxTextView, 15.0f);
                }
                DuxImageView duxImageView = c1468805iF.e;
                if (duxImageView != null) {
                    C1111104Gc.LIZ(14, 14, duxImageView);
                }
            }
            DuxTextView duxTextView2 = c1468805iF.b;
            if (duxTextView2 != null) {
                duxTextView2.setText(data.getTitle());
            }
            LifeMallTopToolsPanelTagListView lifeMallTopToolsPanelTagListView = c1468805iF.d;
            if (lifeMallTopToolsPanelTagListView != null) {
                lifeMallTopToolsPanelTagListView.LIZIZ(data.getValidDesc());
            }
            View view = c1468805iF.c;
            if (view != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1468805iF, new ACListenerS1S0201000_2(i2, this, data, 7));
            if (this.isFirstBind) {
                mobItemEvent(data, "fresh_transformer_show", i2);
            }
            RoundLinearLayout roundLinearLayout2 = this.panelContentContainer;
            if (roundLinearLayout2 != null) {
                roundLinearLayout2.addView(c1468805iF);
            }
            i2 = i3;
        }
        this.isFirstBind = false;
    }

    public final void close(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        if (this.dismissed) {
            return;
        }
        this.dismissed = true;
        if (!z) {
            dismissAllowingStateLoss();
            return;
        }
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.maskView;
        if (frameLayout != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat);
        }
        RoundLinearLayout roundLinearLayout = this.panelContentContainer;
        if (roundLinearLayout != null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(roundLinearLayout, "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(roundLinearLayout, "translationY", 0.0f, -36.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat3);
        }
        if (arrayList.isEmpty()) {
            dismissAllowingStateLoss();
            return;
        }
        C984000bbX c984000bbX = this.topToolsViewModel;
        if (c984000bbX != null && (mutableLiveData = c984000bbX.d) != null) {
            C635702Tg.LIZ(mutableLiveData, 3);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(333L);
        animatorSet.setInterpolator(new PathInterpolator(0.17f, 0.0f, 0.67f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0bgo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.currentAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                RoundLinearLayout roundLinearLayout2 = this.a.panelContentContainer;
                if (roundLinearLayout2 != null) {
                    roundLinearLayout2.setTranslationY(0.0f);
                }
                FrameLayout frameLayout2 = this.a.maskView;
                if (frameLayout2 != null) {
                    frameLayout2.setAlpha(1.0f);
                }
                LifeMallTopToolsPanel lifeMallTopToolsPanel = this.a;
                lifeMallTopToolsPanel.currentAnimator = null;
                if (C978920bTL.LIZJ(lifeMallTopToolsPanel)) {
                    this.a.dismissAllowingStateLoss();
                }
            }
        });
        animatorSet.playTogether(arrayList);
        animatorSet.start();
        this.currentAnimator = animatorSet;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.showNow(manager, str);
        this.dismissed = false;
    }

    public final boolean isClickArea(MotionEvent motionEvent, Rect rect) {
        if (motionEvent == null || rect == null || motionEvent.getRawX() < rect.left || motionEvent.getRawX() > rect.right || motionEvent.getRawY() < rect.top || motionEvent.getRawY() > rect.bottom) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Integer> mutableLiveData;
        C984000bbX c984000bbX;
        MutableLiveData mutableLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1009660cGv.LIZIZ(this);
        initView(view);
        String str = this.targetShowName;
        if (str != null && (c984000bbX = this.topToolsViewModel) != null && (mutableLiveData2 = c984000bbX.c) != null) {
            mutableLiveData2.observe(this, new C1306204x7(new ALambdaS148S1100000_23(this, str, 1)));
        }
        C984000bbX c984000bbX2 = this.topToolsViewModel;
        if (c984000bbX2 != null && (mutableLiveData = c984000bbX2.d) != null) {
            C635702Tg.LIZ(mutableLiveData, 1);
        }
        startShowAnimate();
    }

    private final void uploadExpose(PanelItemStruct panelItemStruct, ImpressionData.Type type) {
        Boolean boolValueOf;
        String objectType;
        String objectSvrData;
        List<String> actions;
        FrequencyInfo frequencyData = panelItemStruct.getFrequencyData();
        String objectIndex = null;
        if (frequencyData != null && (actions = frequencyData.getActions()) != null) {
            String lowerCase = type.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolValueOf = Boolean.valueOf(actions.contains(lowerCase));
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            FrequencyInfo frequencyData2 = panelItemStruct.getFrequencyData();
            if (frequencyData2 != null) {
                objectType = frequencyData2.getObjectType();
            } else {
                objectType = null;
            }
            String strLJFF = C547560LSt.LJFF(objectType);
            if (frequencyData2 != null) {
                objectIndex = frequencyData2.getObjectIndex();
            }
            String str = "";
            if (objectIndex == null) {
                objectIndex = "";
            }
            if (frequencyData2 != null && (objectSvrData = frequencyData2.getObjectSvrData()) != null) {
                str = objectSvrData;
            }
            C984160bbn c984160bbnLIZ = C984150bbm.LIZ(new ImpressionData(type, strLJFF, objectIndex, str), 7);
            MsgUploadManager msgUploadManager = MsgUploadManager.LIZ;
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            msgUploadManager.LIZIZ(application, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c984160bbnLIZ.LIZ));
        }
    }

    @Override // X.InterfaceC1256204p3
    public void onItemClick(PanelItemStruct data, int i) {
        String str;
        NearbyPageType nearbyPageType;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        C1B2O fragment;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        InterfaceC981300bXB interfaceC981300bXB;
        InterfaceC983780bbB interfaceC983780bbBLIZ2;
        Intrinsics.checkNotNullParameter(data, "data");
        close(false);
        NearbyPageType nearbyPageType2 = this.pageType;
        NearbyPageType nearbyPageType3 = NearbyPageType.TAB_GROUP_BUY;
        if (nearbyPageType2 == nearbyPageType3) {
            C1B2O fragment2 = null;
            if (nearbyPageType2 != null && (interfaceC983780bbBLIZ2 = C981170bWy.LIZ(nearbyPageType2)) != null) {
                fragment2 = interfaceC983780bbBLIZ2.getFragment();
            }
            if ((fragment2 instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment2) != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
                interfaceC981300bXB.ND0(true);
            }
        }
        mobItemEvent(data, "fresh_transformer_click", i);
        String jumpUrl = data.getJumpUrl();
        JsonObject jsonObject = new JsonObject();
        if (data.needJumpUndertake()) {
            if (C1009520cGh.LIZ(data.getJumpTargetUrl())) {
                jumpUrl = data.getJumpTargetUrl();
            }
            if (!Intrinsics.areEqual(data.getShowName(), "collection_entry")) {
                jsonObject = new JsonObject();
                C978920bTL.LJFF(data.getDescTrackParams(), jsonObject);
            }
            uploadExpose(data, ImpressionData.Type.CLICK);
            data.setHasUndertaken(true);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> trackParams = data.getTrackParams();
        if (trackParams != null) {
            linkedHashMap.put("life_groupon_entrance_name", String.valueOf(trackParams.get("entrance_name")));
        }
        if (this.pageType == nearbyPageType3) {
            str = "a2552.b735718";
        } else {
            str = "a2552.b834745";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c47327.");
        String btmDCode = data.getBtmDCode();
        if (btmDCode == null) {
            btmDCode = "d0";
        }
        sb.append(btmDCode);
        String strRelease = StringBuilderCache.release(sb);
        NearbyPageType nearbyPageType4 = this.pageType;
        if (nearbyPageType4 != null && (interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType4)) != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('.');
            sb2.append(strRelease);
            String strLJ = C1008860cFd.LJ(fragment, StringBuilderCache.release(sb2), linkedHashMap, null, false, 28);
            if (strLJ != null) {
                C978920bTL.LIZLLL(jsonObject, strLJ);
            }
        }
        if (jumpUrl != null && (nearbyPageType = this.pageType) != null) {
            C978910bTK.LIZLLL(jumpUrl, nearbyPageType, data.getShowName(), jsonObject);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2693, viewGroup, false);
    }

    private final void mobItemEvent(PanelItemStruct panelItemStruct, String str, int i) {
        String strLIZIZ;
        String name;
        String enterFrom;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        C1B2O fragment;
        String strJoinToString$default;
        HashMap map = new HashMap();
        map.put("tool_show_enter_method", "top_view_more");
        NearbyPageType nearbyPageType = this.pageType;
        String str2 = "";
        if (nearbyPageType == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C997300bwz.LIZIZ(nearbyPageType);
        }
        map.put("life_homepage_fresh_type", strLIZIZ);
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(this.pageType);
        if (cityBeanLIZIZ == null || (name = cityBeanLIZIZ.getName()) == null) {
            name = "";
        }
        map.put("current_location_city", name);
        List<TagDesc> validDesc = panelItemStruct.getValidDesc();
        if (validDesc != null && !validDesc.isEmpty()) {
            map.put("tool_red_dot_type", "num_dot");
            List<TagDesc> validDesc2 = panelItemStruct.getValidDesc();
            if (validDesc2 != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(validDesc2, "", null, null, 0, null, AFLambdaS354S0000000_2.get$arr$(96), 30, null)) != null) {
                str2 = strJoinToString$default;
            }
            map.put("tool_red_dot_text", str2);
            C978920bTL.LJ(map, panelItemStruct.getDescTrackParams());
        }
        C978920bTL.LJ(map, panelItemStruct.getTrackParams());
        NearbyPageType nearbyPageType2 = this.pageType;
        if (nearbyPageType2 != null) {
            enterFrom = nearbyPageType2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        map.put("enter_from", enterFrom);
        NearbyPageType nearbyPageType3 = this.pageType;
        if (nearbyPageType3 != null && (interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType3)) != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c47327.");
            String btmDCode = panelItemStruct.getBtmDCode();
            if (btmDCode == null) {
                btmDCode = "d0";
            }
            sb.append(btmDCode);
            C1008860cFd.LJIIJJI(fragment, StringBuilderCache.release(sb), map);
        }
        NearbyPageType nearbyPageType4 = this.pageType;
        if (nearbyPageType4 == null) {
            nearbyPageType4 = NearbyPageType.TAB_GROUP_BUY;
        }
        map.put("life_extra_info", C987290bgq.LIZIZ(nearbyPageType4));
        C1002310c54.LIZJ(str, map);
    }
}
