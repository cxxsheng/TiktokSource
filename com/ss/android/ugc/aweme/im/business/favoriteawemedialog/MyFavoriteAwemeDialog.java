package com.ss.android.ugc.aweme.im.business.favoriteawemedialog;

import X.C01G3;
import X.C1320104zM;
import X.C1326160kVP;
import X.C1326190kVS;
import X.C1435805cv;
import X.C1720800ulv;
import X.C1744080vNT;
import X.C1DEC;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.profile.wrapper.AwemeListCategoryStub;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.favoriteawemedialog.MyFavoriteAwemeFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MyFavoriteAwemeDialog extends BottomSheetDialogFragment {
    public static final C1326190kVS Companion = new Object() { // from class: X.0kVS
    };
    public BottomSheetBehavior<View> behavior;
    public View mContentView;
    public final Lazy conversationId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 342));
    public boolean isSwitchInputView = true;
    public String enterMethod = "";
    public final Lazy fragmentList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(361));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 343));

    /* loaded from: classes31.dex */
    public final class InnerDialog extends BottomSheetDialog implements IMPadComponent {
        public Object handle;
        public final /* synthetic */ MyFavoriteAwemeDialog this$0;

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public void executePadAdaptOperation() {
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public float getPadAdaptContentPaddingTop() {
            return 6.0f;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public int getPadAdaptMaxHeight(float f, float f2) {
            return -1;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
            return null;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public Object getPointer() {
            return this;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public boolean isNeedTopBar() {
            return true;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public Object getHandle() {
            return this.handle;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public IMPadComponent.Type type() {
            return IMPadComponent.Type.IPadDialogAdapter;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public C1DEC getPadAdaptDialogConfig() {
            return new C1DEC(0, null, true, 991);
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            if (C01G3.LIZ(10)) {
                super.onDetachedFromWindow();
            }
            PlatformAbility.LIZIZ.getPad().LJIILL(this);
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public void setHandle(Object obj) {
            this.handle = obj;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
                MyFavoriteAwemeDialog myFavoriteAwemeDialog = this.this$0;
                myFavoriteAwemeDialog.setBehavior(BottomSheetBehavior.from(viewFindViewById));
                BottomSheetBehavior<View> behavior = myFavoriteAwemeDialog.getBehavior();
                if (behavior != null) {
                    behavior.setState(3);
                }
            }
            Window window = getWindow();
            if (window != null) {
                window.setGravity(80);
                window.getAttributes().gravity = 80;
            }
            PlatformAbility.LIZIZ.getPad().LJIIL(this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(MyFavoriteAwemeDialog myFavoriteAwemeDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = myFavoriteAwemeDialog;
        }
    }

    public final BottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final boolean isSwitchInputView() {
        return this.isSwitchInputView;
    }

    private final void fixPeekHeight() {
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kVR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredHeight;
                    BottomSheetBehavior<View> behavior = this.a.getBehavior();
                    if (behavior != null) {
                        View view2 = this.a.getView();
                        if (view2 != null) {
                            measuredHeight = view2.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        behavior.setPeekHeight(measuredHeight);
                    }
                }
            });
        }
    }

    public final String getConversationId() {
        return (String) this.conversationId$delegate.getValue();
    }

    public final List<MyFavoriteAwemeFragment> getFragmentList() {
        return (List) this.fragmentList$delegate.getValue();
    }

    public final C1326160kVP getViewModel() {
        return (C1326160kVP) this.viewModel$delegate.getValue();
    }

    public final void setBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.behavior = bottomSheetBehavior;
    }

    public final void setSwitchInputView(boolean z) {
        this.isSwitchInputView = z;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    @JvmStatic
    public static final MyFavoriteAwemeDialog newInstance(String conversationId) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        MyFavoriteAwemeDialog myFavoriteAwemeDialog = new MyFavoriteAwemeDialog();
        Bundle bundle = new Bundle();
        bundle.putString("key_conversationId", conversationId);
        myFavoriteAwemeDialog.setArguments(bundle);
        return myFavoriteAwemeDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        C1744080vNT.LJ(getViewModel(), LinkScene.MY_FAVORITE);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(this, context, PlatformAbility.LIZIZ.getPad().LJIIIIZZ(R.style.__res_0x7f12089c, true));
    }

    @JvmStatic
    public static final MyFavoriteAwemeDialog newInstance(SessionInfo sessionInfo) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        MyFavoriteAwemeDialog myFavoriteAwemeDialog = new MyFavoriteAwemeDialog();
        Bundle bundle = new Bundle();
        bundle.putString("key_conversationId", sessionInfo.getConversationId());
        myFavoriteAwemeDialog.setArguments(bundle);
        return myFavoriteAwemeDialog;
    }

    private final void initView(final View view) throws Resources.NotFoundException {
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzk);
        final FragmentManager childFragmentManager = getChildFragmentManager();
        viewPager.setAdapter(new FragmentPagerAdapter(childFragmentManager) { // from class: X.0kVJ
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.getFragmentList().size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                return this.a.getFragmentList().get(i);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                AwemeListCategoryStub awemeListCategoryStub = (AwemeListCategoryStub) this.a.getFragmentList().get(i).c.getValue();
                if (awemeListCategoryStub != null) {
                    int i2 = C1326090kVI.LIZ[awemeListCategoryStub.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            return MyFavoriteAwemeFragment.g.get(1);
                        }
                        return "";
                    }
                    return MyFavoriteAwemeFragment.g.get(0);
                }
                return "";
            }
        });
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Leu
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String str;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "chat");
                if (i == 0) {
                    str = "like";
                } else {
                    str = "mine";
                }
                c1849320y7D.LJJIFFI("to_tab", str);
                C1866710yZG.LJFF("change_chat_tab", c1849320y7D.builder());
            }
        });
        DmtTabLayout dmtTabLayout = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        dmtTabLayout.setupWithViewPager((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzk));
        dmtTabLayout.setTabMode(1);
        dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTabLayout.getContext(), R.color.__res_0x7f060198), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTabLayout.getContext(), R.color.TextPrimary));
        int tabCount = dmtTabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            View viewLJIIL = dmtTabLayout.LJIIL(i);
            Intrinsics.checkNotNull(viewLJIIL);
            bindTabAccessibilityDescription(viewLJIIL, i);
        }
        dmtTabLayout.LJIIIIZZ();
        dmtTabLayout.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0hhe
            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabReselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabUnselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabSelected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
                if (tab == null) {
                    return;
                }
                ((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzk)).setCurrentItem(tab.getPosition(), true);
            }
        });
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.send);
        C1720800ulv.LIZIZ(dmtTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0200000_28(this, dmtTextView, 10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 2483));
        getViewModel().a.observe(this, new C1320104zM(new ALambdaS885S0100000_1(view, 188)));
        C1435805cv.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), view.getContext().getResources().getString(R.string.__res_0x7f114b9f));
    }

    private final void bindTabAccessibilityDescription(View view, int i) {
        StringBuilder sb = StringBuilderCache.get();
        List<String> list = MyFavoriteAwemeFragment.g;
        sb.append(MyFavoriteAwemeFragment.g.get(i));
        sb.append(", 按钮");
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        fixPeekHeight();
        C1744080vNT.LIZ(getViewModel(), getConversationId(), LinkScene.MY_FAVORITE);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bb0, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
