package com.ss.android.ugc.aweme.feed.ui.comps;

import X.InterfaceC1659530tB6;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpGold;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.goldbooster_api.sendgold.IGoldInteraction;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AwemeLiteInteractionStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FamiliarCompOpGold extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpGold";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpGold(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(final List<? extends Aweme> list, boolean z) {
        Intent intent;
        AwemeLiteStruct liteInfoV2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct;
        IGoldLikeInteraction iGoldLikeInteractionLIZ;
        IGoldLikeInteraction iGoldLikeInteractionLIZ2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct2;
        AwemeLiteInteractionStruct awemeLiteInteractionStruct3;
        AwemeLiteStruct liteInfoV22;
        Intrinsics.checkNotNullParameter(list, "list");
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        if (fragmentActivityLJJLIIJ != null && fragmentActivityLJJLIIJ.getIntent().getIntExtra("from_task_page", -1) == 1) {
            fragmentActivityLJJLIIJ.getIntent().putExtra("from_task_page", -1);
            IGoldInteraction iGoldInteractionLIZ = GoldInteractionDowngradeImpl.LIZ();
            if (iGoldInteractionLIZ != null) {
                iGoldInteractionLIZ.setFamiliarFromTaskPage(true);
            }
            String stringExtra = fragmentActivityLJJLIIJ.getIntent().getStringExtra("biz_from");
            String stringExtra2 = fragmentActivityLJJLIIJ.getIntent().getStringExtra("campaign_task_token");
            if (StringUtilKt.isNotNullOrEmpty(stringExtra)) {
                IGoldInteraction iGoldInteractionLIZ2 = GoldInteractionDowngradeImpl.LIZ();
                if (stringExtra == null) {
                    stringExtra = "";
                }
                iGoldInteractionLIZ2.setSendGoldTaskBizFrom(stringExtra);
            }
            if (StringUtilKt.isNotNullOrEmpty(stringExtra2)) {
                IGoldInteraction iGoldInteractionLIZ3 = GoldInteractionDowngradeImpl.LIZ();
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                iGoldInteractionLIZ3.setSendGoldCampaignTaskToken(stringExtra2);
            }
            if (!list.isEmpty() && (liteInfoV22 = list.get(0).getLiteInfoV2()) != null && !liteInfoV22.canDoneLiteVideoInteraction) {
                GoldInteractionDowngradeImpl.LIZ().showNoGoldItemPopup(LJJLIIJ());
            }
        }
        FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
        String stringExtra3 = null;
        if ((fragmentActivityLJJLIIJ2 instanceof FragmentActivity) && fragmentActivityLJJLIIJ2 != null && fragmentActivityLJJLIIJ2.getIntent().getIntExtra("gold_like_task", -1) == 1) {
            IGoldLikeInteraction iGoldLikeInteractionLIZ3 = GoldLikeInteractionDowngradeImpl.LIZ();
            if (iGoldLikeInteractionLIZ3 != null) {
                iGoldLikeInteractionLIZ3.setJumpToFamiliarFromTaskPage(true);
            }
            fragmentActivityLJJLIIJ2.getIntent().putExtra("gold_like_task", -1);
            if (!list.isEmpty()) {
                Aweme aweme = list.get(0);
                AwemeLiteStruct liteInfoV23 = aweme.getLiteInfoV2();
                if ((liteInfoV23 == null || (awemeLiteInteractionStruct3 = liteInfoV23.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct3.entranceType != 0) && (liteInfoV2 = aweme.getLiteInfoV2()) != null && (awemeLiteInteractionStruct = liteInfoV2.awemeLiteInteractionInfo) != null && !awemeLiteInteractionStruct.userDigged && (iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ()) != null) {
                    iGoldLikeInteractionLIZ.showGoldLikeUnderTake(fragmentActivityLJJLIIJ2, aweme);
                }
                Iterator<T> it = list.iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    AwemeLiteStruct liteInfoV24 = ((Aweme) it.next()).getLiteInfoV2();
                    if (liteInfoV24 == null || (awemeLiteInteractionStruct2 = liteInfoV24.awemeLiteInteractionInfo) == null || awemeLiteInteractionStruct2.entranceType != 0) {
                        z2 = true;
                    }
                }
                if (!z2 && (iGoldLikeInteractionLIZ2 = GoldLikeInteractionDowngradeImpl.LIZ()) != null) {
                    iGoldLikeInteractionLIZ2.showNoItemToast(fragmentActivityLJJLIIJ2);
                }
            }
        }
        if (list.size() > 0 && GoldBoosterDowngradeImpl.LIZ().getDiggTaskToastStatus()) {
            FragmentActivity fragmentActivityLJJLIIJ3 = LJJLIIJ();
            if (fragmentActivityLJJLIIJ3 != null && (intent = fragmentActivityLJJLIIJ3.getIntent()) != null) {
                stringExtra3 = intent.getStringExtra("uri_string");
            }
            if (StringUtilsKt.isNonNullOrEmpty(stringExtra3)) {
                GoldBoosterDowngradeImpl.LIZ().updateDiggTaskToastStatus(false);
                GoldBoosterDowngradeImpl.LIZ().updateDiggTaskRequestStatus(true);
                ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0964
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strCurrentShowTab;
                        View view;
                        FamiliarCompOpGold familiarCompOpGold = this.a;
                        final Aweme aweme2 = list.get(0);
                        familiarCompOpGold.getClass();
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        if (bottomTabAbility != null) {
                            strCurrentShowTab = bottomTabAbility.currentShowTab();
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar")) {
                            Uri uri = Uri.parse(familiarCompOpGold.LJJLIIJ().getIntent().getStringExtra("uri_string"));
                            String queryParameter = uri.getQueryParameter("digg_task");
                            String queryParameter2 = uri.getQueryParameter("amount_num");
                            if (StringUtilKt.isNotNullOrEmpty(queryParameter) && StringUtilKt.isNotNullOrEmpty(queryParameter2)) {
                                DuxPopover.Builder builder = new DuxPopover.Builder(familiarCompOpGold.LJJLIIJ());
                                builder.LJI = true;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("给好友作品点赞，可得");
                                sb.append(queryParameter2);
                                sb.append("金币哦");
                                builder.setBubbleText(StringBuilderCache.release(sb));
                                builder.setOutSideTouchable(true);
                                builder.LIZ(3);
                                builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.07ua
                                    @Override // X.InterfaceC1036180cxh
                                    public final void bubbleShow() {
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder.appendParam("group_id", aweme2.getAid());
                                        eventMapBuilderNewBuilder.appendParam("author_id", aweme2.getAuthorUid());
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_task_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpGold", "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpGold$handleTaskPageDiggTask$1", "bubbleShow", "()V", "0");
                                    }
                                };
                                DuxPopover duxPopoverBuild = builder.build();
                                Fragment fragment = familiarCompOpGold.getFragment();
                                if (fragment != null && (view = fragment.getView()) != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f6f);
                                }
                                duxPopoverBuild.show(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 3, true);
                            }
                        }
                    }
                });
            }
        }
    }
}
