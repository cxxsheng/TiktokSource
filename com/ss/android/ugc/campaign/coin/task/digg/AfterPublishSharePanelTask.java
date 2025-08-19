package com.ss.android.ugc.campaign.coin.task.digg;

import X.AbstractC19824012aZ;
import X.AbstractC21647719h2;
import X.C09E0;
import X.C1039703vE;
import X.C1102620egr;
import X.C1102690egy;
import X.C1104270ejW;
import X.C1107970epU;
import X.C112J;
import X.C1667410tNo;
import X.C16EX;
import X.C2000907ls;
import X.C549160LYx;
import X.C565630M0g;
import X.InterfaceC1107040enz;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.campaign.coin.task.digg.CoinCollectFriendDiggTaskConnector;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public final class AfterPublishSharePanelTask extends AbstractC19824012aZ<Dialog> {
    public C16EX e;
    public Aweme f;
    public C1102690egy g;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        boolean z;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (!NotificationManager.LIZ().LJJJ(currentActivity, Boolean.FALSE) && !NotificationManager.LIZ().LJJIIJZLJL()) {
            z = false;
        } else {
            z = true;
        }
        if (!(currentActivity instanceof IMainActivity) || !(currentActivity instanceof FragmentActivity)) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) currentActivity);
        if (z) {
            return false;
        }
        String strCurrentShowTab2 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_notification")) {
            return false;
        }
        if (bottomTabAbility != null) {
            strCurrentShowTab2 = bottomTabAbility.currentShowTab();
        }
        if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_profile") || Intrinsics.areEqual(abstractC21647719h2LIZ.getCurrentPagerName(), "page_profile")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        C16EX c16exLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("AfterPublishSharePanelTask", "runAsyncTask");
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        Aweme awemeLJFF = null;
        if (iShareUtilServiceLJJJLIIL != null) {
            c16exLJIIIZ = iShareUtilServiceLJJJLIIL.LJIIIZ();
        } else {
            c16exLJIIIZ = null;
        }
        this.e = c16exLJIIIZ;
        IShareUtilService iShareUtilServiceLJJJLIIL2 = ShareUtilImpl.LJJJLIIL();
        if (iShareUtilServiceLJJJLIIL2 != null) {
            awemeLJFF = iShareUtilServiceLJJJLIIL2.LJFF(this.e);
        }
        this.f = awemeLJFF;
        if (!C1102620egr.LJIIIIZZ) {
            C549160LYx.LIZ(this, false);
            campaignLogger.d("AfterPublishSharePanelTask", "runAsyncTask failed: diggTaskEnabledForOutside false");
            return;
        }
        Aweme aweme = this.f;
        if (aweme == null) {
            C549160LYx.LIZ(this, false);
            campaignLogger.d("AfterPublishSharePanelTask", "runAsyncTask failed: aweme == null");
            return;
        }
        CoinCollectFriendDiggTaskConnector.Companion companion = CoinCollectFriendDiggTaskConnector.LIZ;
        String aid = aweme.getAid();
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 255);
        ALambdaS909S0100000_25 aLambdaS909S0100000_252 = new ALambdaS909S0100000_25(this, 256);
        companion.getClass();
        CoinCollectFriendDiggTaskConnector.Companion.LIZ("collect_friend_like", aid, false, false, aLambdaS909S0100000_25, aLambdaS909S0100000_252);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        AbsActivity absActivityLJJJJZI;
        String jSONString;
        String aid;
        String aid2;
        String str;
        C1104270ejW value;
        C1107970epU c1107970epULIZJ;
        String strReplace$default;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
            if (iShareUtilServiceLJJJLIIL != null) {
                absActivityLJJJJZI = iShareUtilServiceLJJJLIIL.LJJJJZI(context);
            } else {
                absActivityLJJJJZI = null;
            }
            if (absActivityLJJJJZI == null && this.f == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showPopView failed: activity=");
                sb.append(absActivityLJJJJZI);
                sb.append(", aweme=");
                sb.append(this.f);
                campaignLogger.d("AfterPublishSharePanelTask", StringBuilderCache.release(sb));
                return null;
            }
            Bundle bundle = new Bundle();
            C1102690egy c1102690egy = this.g;
            if (c1102690egy != null && (c1107970epULIZJ = c1102690egy.LIZJ()) != null) {
                C2000907ls c2000907ls = (C2000907ls) C09E0.LIZ().fromJson(c1107970epULIZJ.LIZIZ(), C2000907ls.class);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showPopView handlePublishSuccess: ");
                sb2.append(c2000907ls);
                campaignLogger2.d("AfterPublishSharePanelTask", StringBuilderCache.release(sb2));
                String strLJ = c1107970epULIZJ.LJ();
                if (strLJ != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("{}");
                    if (c2000907ls == null || (strLIZ = c2000907ls.LIZ()) == null) {
                        strLIZ = "";
                    }
                    sb3.append(strLIZ);
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJ, "{#gold_num}", StringBuilderCache.release(sb3), false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                c1107970epULIZJ.LJFF(strReplace$default);
                jSONString = FormatExtensionKtKt.toJSONString(c1107970epULIZJ);
            } else {
                jSONString = null;
            }
            bundle.putString("friend_digg_task_key", jSONString);
            bundle.putString("event_type", CoinFriendDiggTaskServiceImpl.LJI().LIZIZ(false));
            Aweme aweme = this.f;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            bundle.putString("group_id", aid);
            bundle.putString("panel_type", "collect_friend_like");
            Aweme aweme2 = this.f;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj == null) {
                CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("inject not found: ");
                sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb4));
            }
            if (!(obj instanceof InterfaceC1107040enz)) {
                obj = null;
            }
            InterfaceC1107040enz interfaceC1107040enz = (InterfaceC1107040enz) obj;
            if (interfaceC1107040enz != null && (value = interfaceC1107040enz.getValue()) != null) {
                str = value.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(aid2, str)) {
                CampaignLogger.INSTANCE.d("AfterPublishSharePanelTask", "showPopView showSharePanel");
                ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
                Intrinsics.checkNotNull(absActivityLJJJJZI);
                Aweme aweme3 = this.f;
                Intrinsics.checkNotNull(aweme3);
                return shareServiceLIZIZ.shareWithoutChannel(absActivityLJJJJZI, null, aweme3, C1667410tNo.LJ(this.f), new InterfaceC2238708j8() { // from class: X.085L
                    @Override // X.InterfaceC2238708j8
                    public final void onInternalEvent(C21629419e5 c21629419e5) {
                    }
                }, bundle);
            }
            CampaignLogger.INSTANCE.d("AfterPublishSharePanelTask", "showPopView aid not equals");
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.dig1.af", "spop1v", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("showPopView throws: ");
            sb5.append(e.getMessage());
            campaignLogger4.d("AfterPublishSharePanelTask", StringBuilderCache.release(sb5));
            return null;
        }
    }
}
