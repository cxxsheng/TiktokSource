package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component;

import X.C429101ew;
import X.InterfaceC1659530tB6;
import Y.ACListenerS263S0200000_44;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S1201000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PaidLiveComponent extends AbsFeedComponent {
    public boolean j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PaidLiveComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidLiveComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public final void LJLIL(String str) {
        Activity activityP;
        Set<String> set = C429101ew.LIZ;
        if (str != null) {
            C429101ew.LIZ.remove(C429101ew.LIZ(str));
        }
        if (this.a.getActivityP() != null && (activityP = this.a.getActivityP()) != null && !activityP.isFinishing()) {
            DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), "网络错误，请稍后重试");
            Activity activityP2 = this.a.getActivityP();
            if (activityP2 != null) {
                activityP2.finish();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        String curUserId;
        Activity activityP;
        if (aweme != null && this.a.feedDataContext().getCurrentItem() != null && aweme.getAwemeType() == 59 && aweme.isPaidLiveVideo()) {
            String aid = aweme.getAid();
            Aweme currentItem = this.a.feedDataContext().getCurrentItem();
            Intrinsics.checkNotNull(currentItem);
            if (!TextUtils.equals(aid, currentItem.getAid())) {
                return false;
            }
            String authorUid = aweme.getAuthorUid();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            if (TextUtils.equals(authorUid, curUserId)) {
                return true;
            }
            if (!aweme.isAlreadyPayLiveVideo()) {
                String authorUid2 = aweme.getAuthorUid();
                String aid2 = aweme.getAid();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid2);
                eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_replay_no_permission_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent", "mobNoPermission", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                Activity activityP2 = this.a.getActivityP();
                if (activityP2 != null && activityP2.isFinishing()) {
                    return false;
                }
                DmtToast.makeNeutralToast(ApplicationHolder.getApplication(), "未购买本场门票，无法观看").show();
                if (this.a.getFeedFromPageP() == 2 && (activityP = this.a.getActivityP()) != null) {
                    activityP.finish();
                }
                return false;
            }
            Set<String> set = C429101ew.LIZ;
            String aid3 = aweme.getAid();
            if ((aid3 == null || !C429101ew.LIZ.contains(C429101ew.LIZ(aid3))) && !aweme.isAlreadyDelivery() && !aweme.isPaidLiveWhiteList()) {
                if (!this.j) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(this.a.getContextP());
                    builder.setMessage("观看回放后将不支持退本场次门票");
                    builder.setNegativeButton("退出观看", new ACListenerS263S0200000_44(this, aweme, 0));
                    builder.setPositiveButton("继续观看", new ACListenerS263S0200000_44(this, aweme, 1));
                    builder.setCancelable(false);
                    builder.create().showDmtDialog();
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
                    eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_replay_no_refund_toast_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent", "checkCanPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)Z", "0");
                    this.j = true;
                }
                return false;
            }
        }
        return true;
    }

    public static void LJJZ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("icon_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_replay_no_refund_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent", "clickMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJL(int i, Long l, String str) {
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        if (l == null) {
            LJLIL(str);
            return;
        }
        int i2 = i - 1;
        Set<String> set = C429101ew.LIZ;
        Intrinsics.checkNotNull(str);
        if (str != null) {
            C429101ew.LIZ.add(C429101ew.LIZ(str));
        }
        this.a.feedPlayerContext().LJJIJL(getCurrentAweme(), true, null);
        Observable observableLIZIZ = LiveOuterService.LLLLLLIL().LLLI().LIZIZ(l.longValue());
        if (observableLIZIZ != null && (observableObserveOn = observableLIZIZ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS27S1201000_44(i2, this, str, l, 0), 45), new AConsumerS131S0100000_44((Function1) new ALambdaS27S1201000_44(i2, this, str, l, 1), 45));
        }
    }
}
