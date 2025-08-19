package com.minigame.merge.miniapp.business.rank;

import X.C0J9U;
import X.C1808920x43;
import X.C1808990x4A;
import X.C1809000x4B;
import X.C1809020x4D;
import X.C1809050x4G;
import X.C1809070x4I;
import X.C1809080x4J;
import X.C1C2M;
import X.C482310Ip0;
import X.C496360JRv;
import X.RunnableC1809040x4F;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.google.android.material.tabs.TabLayout;
import com.minigame.merge.miniapp.business.rank.RankListDialogV2;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RankListDialogV2 extends BdpDialogFragment {
    public static final C1809070x4I Companion = new Object() { // from class: X.0x4I
    };
    public final BdpAppContext appContext;
    public String currentPage;
    public String currentRank;
    public CardView dialogContent;
    public final C1809050x4G mOnScreenOrientationChangedListener;
    public final C1808990x4A rankListContent;
    public ArrayList<View> recyclerList;

    public final C1808920x43 getCurrentDataContent() {
        String str = this.currentPage;
        if (Intrinsics.areEqual(str, "friend")) {
            return this.rankListContent.LIZ;
        }
        if (Intrinsics.areEqual(str, "all")) {
            return this.rankListContent.LIZIZ;
        }
        return null;
    }

    public final void reportMpGameRankListShow() {
        final String strLIZ;
        final BdpAppContext bdpAppContext = this.appContext;
        final String str = this.currentPage;
        C1808920x43 currentDataContent = getCurrentDataContent();
        if (currentDataContent != null) {
            strLIZ = currentDataContent.LIZ();
        } else {
            strLIZ = "";
        }
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0x4E
            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContext bdpAppContext2 = bdpAppContext;
                String str2 = str;
                String str3 = strLIZ;
                C473260IaP c473260IaP = new C473260IaP("mp_game_ranklist_show", bdpAppContext2, null, null);
                c473260IaP.LIZIZ(str2, "tab_type");
                c473260IaP.LIZIZ(str3, "state_type");
                c473260IaP.LIZ();
            }
        }, ThreadPools.defaults(), true);
    }

    private final String getContent() {
        String str = this.rankListContent.LJ;
        int iHashCode = str.hashCode();
        if (iHashCode != 99228) {
            if (iHashCode != 3645428) {
                if (iHashCode == 104080000 && str.equals("month")) {
                    String string = ResUtils.getString(R.string.__res_0x7f11583a);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.mgl_rank_list_desc_month)");
                    return string;
                }
                return "";
            }
            if (str.equals("week")) {
                String string2 = ResUtils.getString(R.string.__res_0x7f11583b);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.mgl_rank_list_desc_week)");
                return string2;
            }
            return "";
        }
        if (str.equals("day")) {
            String string3 = ResUtils.getString(R.string.__res_0x7f115839);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.mgl_rank_list_desc_day)");
            return string3;
        }
        return "";
    }

    private final String getTitle() {
        String str = this.rankListContent.LJ;
        switch (str.hashCode()) {
            case 96673:
                if (!str.equals("all")) {
                    return "";
                }
                String string = ResUtils.getString(R.string.__res_0x7f11583f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.mgl_rank_list_title_general)");
                return string;
            case 99228:
                if (!str.equals("day")) {
                    return "";
                }
                String string2 = ResUtils.getString(R.string.__res_0x7f11583e);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.mgl_rank_list_title_day)");
                return string2;
            case 3645428:
                if (!str.equals("week")) {
                    return "";
                }
                String string3 = ResUtils.getString(R.string.__res_0x7f115841);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.mgl_rank_list_title_week)");
                return string3;
            case 104080000:
                if (!str.equals("month")) {
                    return "";
                }
                String string4 = ResUtils.getString(R.string.__res_0x7f115840);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(R.string.mgl_rank_list_title_month)");
                return string4;
            default:
                return "";
        }
    }

    public final void initWindow() {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = null;
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            attributes = window4.getAttributes();
        }
        if (this.appContext.getAppInfo().isLandScape()) {
            if (attributes != null) {
                getContext();
                attributes.width = (int) C496360JRv.LIZIZ(375.0f);
                attributes.height = -2;
                attributes.gravity = 80;
            }
        } else if (attributes != null) {
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setAttributes(attributes);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setType(1);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
        }
    }

    public final void shareMessage() {
        String str;
        if (Intrinsics.areEqual(this.currentRank, "0")) {
            str = "     ";
        } else if (Intrinsics.areEqual(this.currentPage, "all")) {
            String string = ResUtils.getString(R.string.__res_0x7f11583c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.mgl_rank_list_invite_msg_all)");
            str = String.format(string, Arrays.copyOf(new Object[]{this.currentRank}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            String string2 = ResUtils.getString(R.string.__res_0x7f11583d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.mgl_r…k_list_invite_msg_friend)");
            str = String.format(string2, Arrays.copyOf(new Object[]{this.currentRank}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        ((ShareService) this.appContext.getService(ShareService.class)).shareAppMessage(new ShareAppMessageEntity("invite", str, str, null, "18ym6avavj42i11gjt", null, null, null, null, false, new JSONObject().put("launch_from", "game_ranklist")), "hello", new ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError>() { // from class: X.0wO0
            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onSuccess(SandboxJsonObject data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
            public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                Intrinsics.checkNotNullParameter(failType, "failType");
                Intrinsics.checkNotNullParameter(operateResult, "operateResult");
            }
        });
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ((ScreenOrientationService) this.appContext.getService(ScreenOrientationService.class)).unregisterOnScreenOrientationChangedListener(this.mOnScreenOrientationChangedListener);
    }

    public final void showDialog(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        show(activity.getSupportFragmentManager(), (String) null);
        ((ScreenOrientationService) this.appContext.getService(ScreenOrientationService.class)).registerOnScreenOrientationChangedListener(this.mOnScreenOrientationChangedListener);
    }

    public final void reportMpGameRankListClick(String str) {
        String strLIZ;
        BdpAppContext bdpAppContext = this.appContext;
        String str2 = this.currentPage;
        C1808920x43 currentDataContent = getCurrentDataContent();
        if (currentDataContent != null) {
            strLIZ = currentDataContent.LIZ();
        } else {
            strLIZ = "";
        }
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new RunnableC1809040x4F(bdpAppContext, str2, strLIZ, str), ThreadPools.defaults(), true);
    }

    private final void initRankListBasicView(View view) {
        String title;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvd);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse("https://lf6-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/rank_list/mgl_m_rank_list_background.png"));
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0x4H
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.appContext.getCurrentActivity(), bdpLoadImageOptions);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qva);
        String str = this.rankListContent.LIZLLL;
        if (str != null && str.length() != 0) {
            title = this.rankListContent.LIZLLL;
        } else {
            title = getTitle();
        }
        textView.setText(title);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qu_)).setText(getContent());
    }

    private final void initViewPager(View view) throws Resources.NotFoundException {
        final ArrayList arrayList = new ArrayList();
        if (this.rankListContent.LIZ != null) {
            initListView("friend", arrayList);
        }
        if (this.rankListContent.LIZIZ != null) {
            initListView("all", arrayList);
        }
        final ArrayList<View> arrayList2 = this.recyclerList;
        PagerAdapter pagerAdapter = new PagerAdapter(arrayList2, arrayList) { // from class: X.03gl
            public final ArrayList<View> a;
            public final List<String> b;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return this.b.get(i);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view2, Object object) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(object, "object");
                return Intrinsics.areEqual(view2, object);
            }

            {
                Intrinsics.checkNotNullParameter(arrayList2, "list");
                Intrinsics.checkNotNullParameter(arrayList, "title");
                this.a = arrayList2;
                this.b = arrayList;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                container.addView(this.a.get(i));
                View view2 = this.a.get(i);
                Intrinsics.checkNotNullExpressionValue(view2, "list.get(position)");
                return view2;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i, Object object) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(object, "object");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, this.a.get(i));
            }
        };
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwh);
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwf);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setCurrentItem(!Intrinsics.areEqual(this.rankListContent.LJIIIIZZ, "friend") ? 1 : 0);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0x48
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String str;
                C1809020x4D c1809020x4D;
                RankListDialogV2 rankListDialogV2 = this.a;
                if (Intrinsics.areEqual(arrayList.get(i), "好友榜")) {
                    str = "friend";
                } else {
                    str = "all";
                }
                rankListDialogV2.currentPage = str;
                RankListDialogV2 rankListDialogV22 = this.a;
                C1808920x43 currentDataContent = rankListDialogV22.getCurrentDataContent();
                if (currentDataContent != null) {
                    c1809020x4D = currentDataContent.LIZLLL;
                } else {
                    c1809020x4D = null;
                }
                rankListDialogV22.setBottomItem(c1809020x4D);
                this.a.reportMpGameRankListShow();
                this.a.reportMpGameRankListClick("top_tab");
            }
        });
        tabLayout.setupWithViewPager(viewPager);
    }

    private final void updateSelfRankView(View view) {
        C1809020x4D c1809020x4D;
        C1808920x43 currentDataContent = getCurrentDataContent();
        if (currentDataContent != null && currentDataContent.LIZIZ >= 2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwg).setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvb).setVisibility(0);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vdn), new ACListenerS40S0100000_2(this, 1199));
        C1808920x43 currentDataContent2 = getCurrentDataContent();
        if (currentDataContent2 != null) {
            c1809020x4D = currentDataContent2.LIZLLL;
        } else {
            c1809020x4D = null;
        }
        setBottomItem(c1809020x4D);
    }

    public final void setBottomItem(C1809020x4D c1809020x4D) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        View view = getView();
        TextView textView7 = null;
        if (view != null && (textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vds)) != null) {
            textView6.setText(this.rankListContent.LJII.LIZ());
        }
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vdp);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.rankListContent.LJII.LIZJ(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.appContext.getCurrentActivity();
        bdpLoadImageOptions.angle(C496360JRv.LIZIZ(180.0f));
        Activity currentActivity = this.appContext.getCurrentActivity();
        if (currentActivity != null) {
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(currentActivity, bdpLoadImageOptions);
        }
        if (c1809020x4D == null) {
            View view3 = getView();
            if (view3 != null && (textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vdo)) != null) {
                textView5.setText("暂无成绩");
            }
            View view4 = getView();
            if (view4 != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.vdq)) != null) {
                textView4.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            View view5 = getView();
            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.vdn)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
            }
            this.currentRank = "0";
            return;
        }
        if (Intrinsics.areEqual(String.valueOf(c1809020x4D.LIZLLL()), "0")) {
            View view6 = getView();
            if (view6 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.vdo)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1809020x4D.LIZ().LIZLLL());
                sb.append(this.rankListContent.LIZJ);
                textView3.setText(StringBuilderCache.release(sb));
            }
            View view7 = getView();
            if (view7 != null) {
                textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.vdq);
            }
            if (textView7 != null) {
                textView7.setText("500+");
            }
            View view8 = getView();
            if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.vdn)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            this.currentRank = "500+";
            return;
        }
        View view9 = getView();
        if (view9 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.vdq)) != null) {
            textView2.setText(String.valueOf(c1809020x4D.LIZLLL()));
        }
        View view10 = getView();
        if (view10 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.vdo)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1809020x4D.LIZ().LIZLLL());
            sb2.append(this.rankListContent.LIZJ);
            textView.setText(StringBuilderCache.release(sb2));
        }
        View view11 = getView();
        if (view11 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.vdn)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        this.currentRank = String.valueOf(c1809020x4D.LIZLLL());
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0x4G] */
    public RankListDialogV2(BdpAppContext appContext, C1808990x4A rankListContent) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(rankListContent, "rankListContent");
        this.appContext = appContext;
        this.rankListContent = rankListContent;
        this.recyclerList = new ArrayList<>();
        this.currentRank = "0";
        this.currentPage = "friend";
        this.mOnScreenOrientationChangedListener = new OnScreenOrientationChangedListener() { // from class: X.0x4G
            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener
            public final void onScreenOrientationChanged(int i) {
                this.LIZ.initWindow();
                CardView cardView = this.LIZ.dialogContent;
                if (cardView != null) {
                    cardView.requestLayout();
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.dialogContent = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vdu);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        initWindow();
        this.currentPage = this.rankListContent.LJIIIIZZ;
        initRankListBasicView(view);
        updateSelfRankView(view);
        initViewPager(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qu__res_0x7f0a6faf), new ACListenerS40S0100000_2(this, 1198));
        reportMpGameRankListShow();
    }

    private final void initListView(String str, List<String> list) {
        C1808920x43 c1808920x43;
        String str2;
        if (Intrinsics.areEqual(str, "friend")) {
            c1808920x43 = this.rankListContent.LIZ;
        } else {
            c1808920x43 = this.rankListContent.LIZIZ;
        }
        if (c1808920x43 != null) {
            RecyclerView recyclerView = new RecyclerView(this.appContext.getApplicationContext());
            recyclerView.setLayoutManager(new LinearLayoutManager(this.appContext.getApplicationContext(), 1, false));
            BdpAppContext bdpAppContext = this.appContext;
            RelationType.Companion.getClass();
            String value = C1C2M.LIZ(str).getValue();
            C1809080x4J c1809080x4J = RankType.Companion;
            String str3 = this.rankListContent.LJ;
            c1809080x4J.getClass();
            String value2 = C1809080x4J.LIZ(str3).getValue();
            C1808990x4A c1808990x4A = this.rankListContent;
            recyclerView.setAdapter(new RankListAdapter(bdpAppContext, c1808920x43, new C1809000x4B(value2, c1808990x4A.LJFF, value, c1808990x4A.LIZJ, 0, 0, c1808990x4A.LIZLLL, c1808990x4A.LJIIIZ, 96)));
            this.recyclerList.add(recyclerView);
            if (Intrinsics.areEqual(str, "friend")) {
                str2 = "好友榜";
            } else {
                str2 = "总榜";
            }
            list.add(str2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2496, viewGroup, false);
    }
}
