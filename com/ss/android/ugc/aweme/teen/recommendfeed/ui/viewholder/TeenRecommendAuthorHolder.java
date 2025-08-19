package com.ss.android.ugc.aweme.teen.recommendfeed.ui.viewholder;

import X.C1295300jhd;
import X.C1298460jmj;
import X.C1651406Rx;
import X.C2190108bI;
import X.C874400YBv;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS270S0200000_4;
import Y.AConsumerS92S0100000_4;
import Y.ASListenerS1S0100000_4;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.theme.ForceDayNight;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorVideo;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.adapter.TeenRecommendWorkAdapter;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class TeenRecommendAuthorHolder extends RecyclerView.ViewHolder {
    public Function2<? super TeenRecommendAuthorAndWorks, ? super Boolean, Unit> a;
    public Function2<? super TeenRecommendAuthorAndWorks, ? super Integer, Unit> b;
    public final TeenAvatarImageWithVerify c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final RecyclerView h;
    public TeenRecommendWorkAdapter i;
    public TeenRecommendAuthorAndWorks j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f13001m;
    public final int n;
    public boolean o;

    public final int k2() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = this.h.getLayoutManager();
        View view = null;
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager == null) {
            return 0;
        }
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.h.findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        }
        int[] iArr = new int[2];
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        return this.f13001m + ((iFindFirstCompletelyVisibleItemPosition * this.k) - iArr[0]);
    }

    public final void i2() {
        User author;
        boolean z;
        long minorAwemeCount;
        TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks = this.j;
        if (teenRecommendAuthorAndWorks == null || (author = teenRecommendAuthorAndWorks.getAuthor()) == null) {
            return;
        }
        ArrayList<Aweme> awemeList = teenRecommendAuthorAndWorks.getAwemeList();
        if (awemeList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
            Iterator<Aweme> it = awemeList.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                User author2 = next.getAuthor();
                if (author2 != null) {
                    author2.setMinorSubscribeStatus(author.getMinorSubscribeStatus());
                }
                User author3 = next.getAuthor();
                if (author3 != null) {
                    author3.setMinorSubscribedCount(author.getMinorSubscribedCount());
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
        if (ModelExtKt.LJIIIZ(author)) {
            this.f.setText(R.string.__res_0x7f118802);
            this.f.setBackgroundResource(R.drawable.__res_0x7f085e87);
            this.f.setTextColor(UiExtKt.LJII(R.color.__res_0x7f060095));
        } else {
            this.f.setBackgroundResource(R.drawable.__res_0x7f085e7a);
            this.f.setTextColor(UiExtKt.LJII(R.color.white));
            DmtTextView mSubscribeBtn = this.f;
            Intrinsics.checkNotNullExpressionValue(mSubscribeBtn, "mSubscribeBtn");
            C2190108bI.LIZ(mSubscribeBtn);
        }
        String strLIZ = C874400YBv.LIZ(author.getMinorSubscribedCount());
        String recommendReason = teenRecommendAuthorAndWorks.getRecommendReason();
        if (recommendReason != null && recommendReason.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            User author4 = teenRecommendAuthorAndWorks.getAuthor();
            if (author4 != null) {
                minorAwemeCount = author4.getMinorAwemeCount();
            } else {
                minorAwemeCount = 0;
            }
            String strLIZ2 = C874400YBv.LIZ(minorAwemeCount);
            DmtTextView dmtTextView = this.e;
            String str = String.format(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188bb), Arrays.copyOf(new Object[]{strLIZ, strLIZ2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView.setText(str);
            this.g.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView2 = this.e;
        String str2 = String.format(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188bc), Arrays.copyOf(new Object[]{strLIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        dmtTextView2.setText(str2);
        this.g.setText(teenRecommendAuthorAndWorks.getRecommendReason());
        this.g.setVisibility(0);
    }

    public final void j2(int i) {
        int size;
        int width;
        ArrayList<TeenRecommendAuthorVideo> videoList;
        TeenRecommendWorkAdapter teenRecommendWorkAdapter = this.i;
        if (teenRecommendWorkAdapter != null) {
            TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks = this.j;
            boolean z = true;
            if (teenRecommendAuthorAndWorks != null && (videoList = teenRecommendAuthorAndWorks.getVideoList()) != null) {
                size = videoList.size();
            } else {
                size = 1;
            }
            int i2 = ((size - 1) * this.k) + (this.l / 2);
            if (this.itemView.getWidth() <= 0) {
                width = this.n;
            } else {
                width = this.itemView.getWidth();
            }
            if (i <= i2 - width) {
                z = false;
            }
            teenRecommendWorkAdapter.setShowFooter(z);
        }
    }

    public final void l2(User user) {
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "homepage_follow"), TuplesKt.to("enter_method", "follow_small_card_button"), TuplesKt.to("enter_position", "recom_author"));
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.LJIIIZ(null, user, mapHashMapOf, null, new AConsumerS270S0200000_4(user, this, 2), new AConsumerS92S0100000_4(this, 49));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenRecommendAuthorHolder(View itemView) {
        FragmentActivity fragmentActivity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = (TeenAvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_v_res_0x7f0aaae4);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_w_res_0x7f0aaae5);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_y_res_0x7f0aaae7);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_x_res_0x7f0aaae6);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_z_res_0x7f0aaae8);
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_2_res_0x7f0aaaeb);
        this.k = (int) UIUtils.dip2Px(itemView.getContext(), 106.0f);
        this.l = (int) UIUtils.dip2Px(itemView.getContext(), 60.0f);
        this.f13001m = (int) UIUtils.dip2Px(itemView.getContext(), 14.0f);
        this.n = ScreenUtils.getScreenWidth(itemView.getContext());
        if (C1295300jhd.LIZ()) {
            Context context = itemView.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                ScrollSwitchViewModel.Companion.get(fragmentActivity).getScreenOrientation().observe(fragmentActivity, new C1651406Rx(new ALambdaS888S0100000_4(this, 741)));
            }
        }
    }

    public final void h2(final TeenRecommendAuthorAndWorks data) {
        UserVerify userVerifyLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        this.j = data;
        User author = data.getAuthor();
        String uid = null;
        if (author != null) {
            userVerifyLJFF = ModelExtKt.LJFF(0, author);
        } else {
            userVerifyLJFF = null;
        }
        TeenAvatarImageWithVerify teenAvatarImageWithVerify = this.c;
        if (teenAvatarImageWithVerify != null) {
            teenAvatarImageWithVerify.l = ForceDayNight.DARK;
            teenAvatarImageWithVerify.setVerifyIconSize((int) UIUtils.dip2Px(UiExtKt.LJI(), 16.0f));
        }
        TeenAvatarImageWithVerify teenAvatarImageWithVerify2 = this.c;
        if (teenAvatarImageWithVerify2 != null) {
            teenAvatarImageWithVerify2.setTeenOverstepSize(0);
        }
        TeenAvatarImageWithVerify teenAvatarImageWithVerify3 = this.c;
        if (teenAvatarImageWithVerify3 != null) {
            teenAvatarImageWithVerify3.setUserData(userVerifyLJFF);
        }
        User author2 = data.getAuthor();
        if (author2 != null) {
            this.d.setText(author2.getNickname());
            i2();
        }
        ArrayList<TeenRecommendAuthorVideo> videoList = data.getVideoList();
        if (videoList != null && !videoList.isEmpty()) {
            Iterator<TeenRecommendAuthorVideo> it = videoList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (it.next().getItemType() == 2) {
                    z = true;
                }
            }
            if (!z) {
                TeenRecommendAuthorVideo teenRecommendAuthorVideo = new TeenRecommendAuthorVideo();
                teenRecommendAuthorVideo.setItemType(2);
                videoList.add(teenRecommendAuthorVideo);
            }
            int size = videoList.size();
            int size2 = this.k;
            int i = size * size2;
            int i2 = this.n;
            if (i < i2) {
                size2 = (((i2 - (size2 * (videoList.size() - 1))) - this.f13001m) - this.l) + this.k;
            }
            if (this.i == null) {
                TeenRecommendWorkAdapter teenRecommendWorkAdapter = new TeenRecommendWorkAdapter();
                teenRecommendWorkAdapter.x = new ALambdaS888S0100000_4(this, 742);
                this.i = teenRecommendWorkAdapter;
                RecyclerView recyclerView = this.h;
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                this.h.setAdapter(this.i);
                this.h.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08jh
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, int i3, RecyclerView parent) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        if (i3 == 0) {
                            outRect.set(this.a.f13001m, 0, 0, 0);
                        } else {
                            super.getItemOffsets(outRect, i3, parent);
                        }
                    }
                });
                this.h.addOnScrollListener(new ASListenerS1S0100000_4(this, 4));
            }
            this.o = false;
            TeenRecommendWorkAdapter teenRecommendWorkAdapter2 = this.i;
            if (teenRecommendWorkAdapter2 != null) {
                teenRecommendWorkAdapter2.y = size2;
                teenRecommendWorkAdapter2.setData(videoList);
            }
        }
        TimonTransmit.android_view_View_post(this.h, new Runnable() { // from class: X.08je
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.h.scrollBy(data.getTargetScrollDx() - this.a.k2(), 0);
                this.a.j2(data.getTargetScrollDx());
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS42S0100000_4(this, 560));
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        User author3 = data.getAuthor();
        if (author3 != null) {
            uid = author3.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_recom_author_show", mapBuilder);
    }
}
