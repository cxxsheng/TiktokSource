package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.AbstractC1676830td0;
import X.C1023090cca;
import X.C1115780f25;
import X.C1173004bd;
import X.C1675320taZ;
import X.C1676200tbz;
import X.C1676310tcA;
import X.C1676390tcI;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlDeleteCardOpt;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.DeleteCardType;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayGameConfig;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedGameEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedDirectPlayCardComponent extends AbstractC1676830td0 {
    public static final int f;
    public final InterfaceC1659530tB6 b;
    public FeedDirectPlayCardViewModel c;
    public Aweme d;
    public int e;

    public final InterfaceC1659530tB6 getContext() {
        return this.b;
    }

    static {
        int iIntValue;
        Integer numLJFF = FeedDirectPlayGameConfig.LIZ().LJFF();
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 5;
        }
        f = iIntValue;
    }

    public FeedDirectPlayCardComponent(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.e = f;
    }

    @Override // X.AbstractC1676830td0
    public void onRecommendRefreshResult(C1023090cca refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        super.onRecommendRefreshResult(refreshInfo);
        Integer num = refreshInfo.LIZIZ;
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 8) {
                if (num.intValue() == 4) {
                    int i = this.e - 1;
                    this.e = i;
                    if (i == 0) {
                        this.e = f;
                        final DeleteCardType deleteCardType = DeleteCardType.LOAD_MORE;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tcC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String aid;
                                String aid2;
                                C1676200tbz c1676200tbz;
                                C1676200tbz c1676200tbz2;
                                Aweme aweme;
                                C1676390tcI c1676390tcI;
                                InterfaceC1659530tB6 context = this.a.getContext();
                                DeleteCardType deleteType = deleteCardType;
                                Aweme aweme2 = this.a.d;
                                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                    aid = "";
                                }
                                Intrinsics.checkNotNullParameter(deleteType, "deleteType");
                                FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
                                Iterator<Map.Entry<String, C1676200tbz>> it = C1676310tcA.LIZJ.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry<String, C1676200tbz> next = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    Map.Entry<String, C1676200tbz> entry = next;
                                    String key = entry.getKey();
                                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                                    C1676200tbz value = entry.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                                    C1676200tbz c1676200tbz3 = value;
                                    if (!Intrinsics.areEqual(key, aid)) {
                                        String appId = c1676200tbz3.LIZJ.getAppId();
                                        if (appId != null && (c1676390tcI = C1676310tcA.LIZIZ.get(appId)) != null && !c1676390tcI.LJIILLIIL) {
                                            return;
                                        }
                                        Aweme aweme3 = c1676200tbz3.LIZIZ;
                                        if (aweme3 != null) {
                                            C1676310tcA.LJFF(deleteType, aweme3, context, null, null, c1676200tbz3, 24);
                                        }
                                        it.remove();
                                    } else {
                                        return;
                                    }
                                }
                                if (Intrinsics.areEqual(FeedDirectPlayGameConfig.LIZ().LIZLLL(), Boolean.FALSE) || !FeedAlienCardControlDeleteCardOpt.LIZ()) {
                                    return;
                                }
                                Iterator<Map.Entry<String, C1676390tcI>> it2 = C1676310tcA.LIZIZ.entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry<String, C1676390tcI> next2 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    Map.Entry<String, C1676390tcI> entry2 = next2;
                                    String key2 = entry2.getKey();
                                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                                    String str = key2;
                                    C1676390tcI value2 = entry2.getValue();
                                    FeedDirectPlayCardInfo feedDirectPlayCardInfo = null;
                                    if (value2 != null && (c1676200tbz2 = value2.LJIIJ) != null && (aweme = c1676200tbz2.LIZIZ) != null) {
                                        aid2 = aweme.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    if (Intrinsics.areEqual(aid2, aid)) {
                                        return;
                                    }
                                    if (value2 != null) {
                                        value2.LIZ();
                                        value2.LIZIZ();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("finishGame instance after finishGameByRefresh: ");
                                        sb.append(str);
                                        C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
                                    }
                                    if (feedDirectPlayCardViewModelLJIIL != null) {
                                        if (value2 != null && (c1676200tbz = value2.LJIIJ) != null) {
                                            feedDirectPlayCardInfo = c1676200tbz.LIZJ;
                                        }
                                        feedDirectPlayCardViewModelLJIIL.Yk1(feedDirectPlayCardInfo, FeedGameEvent.LOADED_FAILED);
                                    }
                                    it2.remove();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            this.e = f;
            final DeleteCardType deleteCardType2 = DeleteCardType.REFRESH;
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tcC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String aid;
                    String aid2;
                    C1676200tbz c1676200tbz;
                    C1676200tbz c1676200tbz2;
                    Aweme aweme;
                    C1676390tcI c1676390tcI;
                    InterfaceC1659530tB6 context = this.a.getContext();
                    DeleteCardType deleteType = deleteCardType2;
                    Aweme aweme2 = this.a.d;
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    Intrinsics.checkNotNullParameter(deleteType, "deleteType");
                    FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
                    Iterator<Map.Entry<String, C1676200tbz>> it = C1676310tcA.LIZJ.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, C1676200tbz> next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        Map.Entry<String, C1676200tbz> entry = next;
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        C1676200tbz value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        C1676200tbz c1676200tbz3 = value;
                        if (!Intrinsics.areEqual(key, aid)) {
                            String appId = c1676200tbz3.LIZJ.getAppId();
                            if (appId != null && (c1676390tcI = C1676310tcA.LIZIZ.get(appId)) != null && !c1676390tcI.LJIILLIIL) {
                                return;
                            }
                            Aweme aweme3 = c1676200tbz3.LIZIZ;
                            if (aweme3 != null) {
                                C1676310tcA.LJFF(deleteType, aweme3, context, null, null, c1676200tbz3, 24);
                            }
                            it.remove();
                        } else {
                            return;
                        }
                    }
                    if (Intrinsics.areEqual(FeedDirectPlayGameConfig.LIZ().LIZLLL(), Boolean.FALSE) || !FeedAlienCardControlDeleteCardOpt.LIZ()) {
                        return;
                    }
                    Iterator<Map.Entry<String, C1676390tcI>> it2 = C1676310tcA.LIZIZ.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<String, C1676390tcI> next2 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        Map.Entry<String, C1676390tcI> entry2 = next2;
                        String key2 = entry2.getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                        String str = key2;
                        C1676390tcI value2 = entry2.getValue();
                        FeedDirectPlayCardInfo feedDirectPlayCardInfo = null;
                        if (value2 != null && (c1676200tbz2 = value2.LJIIJ) != null && (aweme = c1676200tbz2.LIZIZ) != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(aid2, aid)) {
                            return;
                        }
                        if (value2 != null) {
                            value2.LIZ();
                            value2.LIZIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("finishGame instance after finishGameByRefresh: ");
                            sb.append(str);
                            C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
                        }
                        if (feedDirectPlayCardViewModelLJIIL != null) {
                            if (value2 != null && (c1676200tbz = value2.LJIIJ) != null) {
                                feedDirectPlayCardInfo = c1676200tbz.LIZJ;
                            }
                            feedDirectPlayCardViewModelLJIIL.Yk1(feedDirectPlayCardInfo, FeedGameEvent.LOADED_FAILED);
                        }
                        it2.remove();
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1676830td0
    public void onPageSelected(int i) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String appId;
        Activity activityP;
        Aweme item = this.b.feedDataContext().getItem(i + 1);
        if (item != null && (feedEventCardInfo = item.feedEventCardInfo) != null && Intrinsics.areEqual(feedEventCardInfo.businessId, BusinessIdModel.FEED_MINIGAME.getBusinessId()) && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            this.e = f;
            try {
                C1676200tbz c1676200tbzLJIILL = C1676310tcA.LJIILL(item.getAid());
                if (c1676200tbzLJIILL != null && c1676200tbzLJIILL.LIZIZ()) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("game_info");
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                FeedDirectPlayCardInfo feedDirectPlayCardInfo = (FeedDirectPlayCardInfo) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, FeedDirectPlayCardInfo.class);
                if (feedDirectPlayCardInfo != null) {
                    appId = feedDirectPlayCardInfo.getAppId();
                } else {
                    appId = null;
                }
                C1676390tcI c1676390tcILJIILJJIL = C1676310tcA.LJIILJJIL(appId);
                if (c1676390tcILJIILJJIL == null) {
                    C1676310tcA.LJFF(DeleteCardType.EMPTY_INSTANCE, item, this.b, "game_null", null, null, 48);
                    return;
                }
                if (!c1676390tcILJIILJJIL.LJIILLIIL) {
                    FeedGameEvent feedGameEvent = FeedGameEvent.LOADING;
                    DeleteCardType deleteCardType = DeleteCardType.SCENE_UNLOAD;
                    String str2 = "直玩游戏场景没有加载完成";
                    if (!c1676390tcILJIILJJIL.LJIILL) {
                        deleteCardType = DeleteCardType.LOADED_FAILED;
                        str2 = "直玩游戏首帧没有渲染完成";
                        if (c1676390tcILJIILJJIL.LJIILJJIL) {
                            feedGameEvent = FeedGameEvent.LOADED_FAILED;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteCard before bind: ");
                    sb.append(deleteCardType);
                    sb.append(' ');
                    sb.append(str2);
                    C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb));
                    FeedDirectPlayCardViewModel feedDirectPlayCardViewModel = this.c;
                    if (feedDirectPlayCardViewModel != null) {
                        feedDirectPlayCardViewModel.Yk1(feedDirectPlayCardInfo, feedGameEvent);
                    }
                    C1676310tcA.LJFF(deleteCardType, item, this.b, String.valueOf(c1676390tcILJIILJJIL.LJIIZILJ), feedGameEvent, null, 32);
                    if (C1676310tcA.LJIILLIIL(feedDirectPlayCardInfo.isTestUser()) && (activityP = this.b.getActivityP()) != null) {
                        DuxToastV2.INSTANCE.LJFF(activityP, new DuxToastContent.DuxToastTextContent(str2), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.fee87", "opagsel1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC1676830td0
    public void onCardInsert(C1675320taZ cardInfo) {
        String aid;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String aid2;
        String strRelease;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        super.onCardInsert(cardInfo);
        String str2 = cardInfo.LIZ;
        BusinessIdModel businessIdModel = BusinessIdModel.FEED_MINIGAME;
        if (!Intrinsics.areEqual(str2, businessIdModel.getBusinessId())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardInsert: ");
        Aweme aweme = cardInfo.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1676310tcA.LJIIZILJ(cardInfo.LIZIZ, StringBuilderCache.release(sb));
        Aweme aweme2 = cardInfo.LIZIZ;
        if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("game_info");
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                FeedDirectPlayCardInfo feedDirectPlayCardInfo = (FeedDirectPlayCardInfo) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, FeedDirectPlayCardInfo.class);
                Aweme aweme3 = cardInfo.LIZIZ;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                feedDirectPlayCardInfo.setCardId(aid2);
                if (TextUtils.isEmpty(feedDirectPlayCardInfo.getSchema())) {
                    AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                    String businessId = businessIdModel.getBusinessId();
                    Aweme aweme4 = cardInfo.LIZIZ;
                    Intrinsics.checkNotNull(aweme4);
                    InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                    alienCardTemplateManager.getClass();
                    AlienCardTemplateManager.LIZLLL(aweme4, interfaceC1659530tB6, businessId);
                    return;
                }
                String appId = feedDirectPlayCardInfo.getAppId();
                if (appId != null) {
                    InterfaceC1659530tB6 interfaceC1659530tB62 = this.b;
                    Aweme aweme5 = cardInfo.LIZIZ;
                    Intrinsics.checkNotNull(feedDirectPlayCardInfo);
                    C1676310tcA.LJIJ(appId, new C1676200tbz(interfaceC1659530tB62, aweme5, feedDirectPlayCardInfo));
                    this.e = f;
                    if (C1676310tcA.LJIILLIIL(feedDirectPlayCardInfo.isTestUser())) {
                        if (Intrinsics.areEqual(feedDirectPlayCardInfo.isFeedInner(), Boolean.TRUE)) {
                            feedDirectPlayCardInfo.setPreLaunchTime(System.currentTimeMillis());
                            C1115780f25.LIZ(DuxToastV2.INSTANCE, this.b.getActivityP(), "当前场景可触发直玩卡片，游戏预启动中，请在此页面等待首帧渲染...", 3000);
                            return;
                        }
                        if (feedDirectPlayCardInfo.getGameAdType() == 2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("正在预启动试玩游戏，倒计时");
                            sb2.append(feedDirectPlayCardInfo.getTimeoutSec());
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            strRelease = "正在预启动游戏";
                        }
                        Context contextP = this.b.getContextP();
                        if (contextP != null) {
                            DuxToast.showText(contextP, strRelease);
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.fee87", "ocarins", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onInsert card json exception: ");
                sb3.append(e.getMessage());
                C1676310tcA.LJIIZILJ(null, StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // X.AbstractC1676830td0
    public void onViewCreated(View view, Bundle bundle) {
        FeedDirectPlayCardViewModel feedDirectPlayCardViewModel;
        super.onViewCreated(view, bundle);
        Fragment fragmentP = this.b.getFragmentP();
        if (fragmentP != null) {
            try {
                feedDirectPlayCardViewModel = (FeedDirectPlayCardViewModel) ViewModelProviders.of(fragmentP, new ViewModelProvider.Factory() { // from class: X.0X0W
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <T extends ViewModel> T create(Class<T> modelClass) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        return new FeedDirectPlayCardViewModel();
                    }
                }).get(FeedDirectPlayCardViewModel.class);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.fee87", "ovcr", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                feedDirectPlayCardViewModel = null;
            }
            this.c = feedDirectPlayCardViewModel;
            if (feedDirectPlayCardViewModel != null) {
                ((LiveData) feedDirectPlayCardViewModel.d.getValue()).observe(fragmentP, new C1173004bd(new ALambdaS917S0100000_33(this, 375)));
            }
        }
    }
}
