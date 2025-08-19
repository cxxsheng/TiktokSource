package com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory;

import X.AbstractC1674240tYp;
import X.C1021250cZc;
import X.C1674180tYj;
import X.C1674200tYl;
import X.C1675600tb1;
import X.C1677160tdX;
import X.C1677340tdp;
import X.C21620319cc;
import X.C2172808Wl;
import X.C689430QuI;
import X.C794602wn;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import X.InterfaceC1677240tdf;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaptionBlackList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public abstract class AbsAlienCardFactory implements InterfaceC1677240tdf {
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        return null;
    }

    public void LJIIZILJ() {
    }

    public Map LJIJ(Aweme aweme) {
        return null;
    }

    public Map LJIJI(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Deprecated(message = "被废弃的接口", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public boolean LJIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int getAwemeType() {
        return 145;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void getScene() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final C1677340tdp LIZ() {
        return C1677340tdp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1677110tdS LJIILIIL() {
        return new C1677160tdX();
    }

    public AbstractC1674240tYp LJIILLIIL() {
        return new AbstractC1674240tYp() { // from class: X.0tdg
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1653600t1X getCallback() {
        return LJIILLIIL();
    }

    public AbsAlienCardFactory() {
        C794602wn.LIZ.put(new AnonymousClass1(this), getBusinessId());
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int LIZJ(Aweme aweme) {
        LJIIZILJ();
        return 3;
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Aweme, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, AbsAlienCardFactory.class, "matchRules", "matchRules(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Aweme aweme) {
            return Boolean.valueOf(((AbsAlienCardFactory) this.receiver).LJIIIIZZ(aweme));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LJFF(aweme) && LJIJJ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJIIL(Aweme aweme) {
        if ((LJIL() || C1021250cZc.LIZ(aweme)) && aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public boolean LJIJJ(Aweme aweme) {
        String str;
        FeedEventCardInfo feedEventCardInfo;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, getBusinessId().getBusinessId());
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LIZIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return LJIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String strLIZLLL = LIZLLL(aweme, interfaceC1659530tB6);
        if (!TextUtils.isEmpty(strLIZLLL)) {
            try {
                return Intrinsics.areEqual(Uri.parse(strLIZLLL).getQueryParameter("need_destroy_when_unbind"), ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.typ.lyn78.fac.AbsAlienCardFactory", "needDestroyWhenUnbind", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext oldHunterContext, HunterContext newHunterContext) {
        String strOptString;
        Aweme awemeById;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
        Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
        Boolean boolLJIJJLI = LJIJJLI(oldHunterContext, newHunterContext);
        if (Intrinsics.areEqual(boolLJIJJLI, Boolean.TRUE)) {
            HunterDynamicData hunterDynamicData = oldHunterContext.LJIILIIL;
            if (hunterDynamicData != null && (jSONObject = hunterDynamicData.LIZIZ) != null) {
                strOptString = jSONObject.optString("aweme_id");
            } else {
                strOptString = null;
            }
            ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
            if (strOptString != null && (awemeById = AwemeService.LJIJI().getAwemeById(strOptString)) != null) {
                C1674180tYj.LIZ(awemeById, boolLJIJJLI, "is_pre_create");
            }
        }
        return boolLJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        Fragment fragmentP;
        Integer numValueOf;
        HunterCachePool hunterCachePool = null;
        if (LJIL() || C1021250cZc.LIZ(aweme)) {
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            if (interfaceC1659530tB6 != null) {
                fragmentP = interfaceC1659530tB6.getFragmentP();
            } else {
                fragmentP = null;
            }
            String businessId = getBusinessId().getBusinessId();
            if (fragmentP != null) {
                alienCardTemplateManager.getClass();
                numValueOf = Integer.valueOf(fragmentP.hashCode());
            } else {
                numValueOf = null;
            }
            alienCardTemplateManager.getClass();
            Lazy lazy = AlienCardTemplateManager.LJIIIIZZ;
            Map map = (Map) ((Map) lazy.getValue()).get(numValueOf);
            if (map == null || (hunterCachePool = (HunterCachePool) map.get(businessId)) == null) {
                hunterCachePool = new HunterCachePool(3, 2, 0);
                Map linkedHashMap = (Map) ((Map) lazy.getValue()).get(numValueOf);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(businessId, hunterCachePool);
                ((Map) lazy.getValue()).put(numValueOf, linkedHashMap);
            }
        }
        return hunterCachePool;
    }

    public Boolean LJIJJLI(HunterContext oldHunterContext, HunterContext newHunterContext) {
        boolean zBooleanValue;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
        Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
        Object obj = null;
        try {
            HunterDynamicData hunterDynamicData = oldHunterContext.LJIILIIL;
            if (hunterDynamicData == null || (jSONObject = hunterDynamicData.LIZIZ) == null) {
                strOptString = null;
            } else {
                strOptString = jSONObject.optString("aweme_id");
            }
            HunterDynamicData hunterDynamicData2 = newHunterContext.LJIILIIL;
            if (hunterDynamicData2 != null && (jSONObject2 = hunterDynamicData2.LIZIZ) != null) {
                strOptString2 = jSONObject2.optString("aweme_id");
            } else {
                strOptString2 = null;
            }
            return Boolean.valueOf(TextUtils.equals(strOptString, strOptString2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.typ.lyn78.fac.IAlienCardFactory$DefaultImpls", "meecaost", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Object obj2 = (Void) obj;
            if (obj2 != null) {
                zBooleanValue = ((Boolean) obj2).booleanValue();
            } else {
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        BulletHolderManager.LIZ.getClass();
        String strLJ = BulletHolderManager.LJ(aweme);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (AlienCardLargeFontAdaption.LIZ()) {
            AlienCardLargeFontAdaptionBlackList.UNDEFINE undefine = AlienCardLargeFontAdaptionBlackList.LIZ;
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (str = feedEventCardInfo.businessId) != null) {
                Lazy lazy = AlienCardLargeFontAdaptionBlackList.LIZIZ;
                if (lazy.getValue() != AlienCardLargeFontAdaptionBlackList.UNDEFINE.INSTANCE && !((ArrayList) lazy.getValue()).contains(str)) {
                    FeedFontMode feedFontModeLIZIZ = C21620319cc.LIZIZ.LIZIZ();
                    int i = C2172808Wl.LIZ[feedFontModeLIZIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        linkedHashMap.put("enable_font_scale", ProfileManager.VERSION);
                        linkedHashMap.put("font_scale", String.valueOf(FeedFontMode.SCALE_115.getValue()));
                        linkedHashMap.put("native_font_scale", String.valueOf(feedFontModeLIZIZ.getValue()));
                    }
                }
            }
        }
        Uri uri = Uri.parse(strLJ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String string = HunterUtilsKt.LIZ(uri, linkedHashMap).toString();
        Intrinsics.checkNotNullExpressionValue(string, "let(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [org.json.JSONObject] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LJIIJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String imprId;
        String str;
        String str2;
        String eventType;
        String str3;
        Activity activityP;
        FeedCardTemplateInfo feedCardTemplateInfo;
        ?? jSONObject;
        FeedParam feedParamP;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventTrackInfo feedCardEventTrackInfo2;
        if (aweme == null) {
            return LJIJI(aweme, interfaceC1659530tB6);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        LogPbBean logPbBean = aweme.logPb;
        String str4 = "";
        if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
            imprId = "";
        }
        linkedHashMap.put("impr_id", imprId);
        linkedHashMap.put("is_from_ad", Integer.valueOf(iLJIIIZ));
        int i = 1;
        if (iLJIIIZ != 1) {
            i = 0;
        }
        linkedHashMap.put("if_dou", Integer.valueOf(i));
        linkedHashMap.put("feed_count", Integer.valueOf(aweme.getFeedFetchCount()));
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo == null || (feedCardTemplateInfo3 = feedEventCardInfo.feedCardTemplate) == null || (feedCardEventTrackInfo2 = feedCardTemplateInfo3.eventTrack) == null || (str = feedCardEventTrackInfo2.transType) == null) {
            str = "";
        }
        linkedHashMap.put("trans_type", str);
        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
        if (feedEventCardInfo2 == null || (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) == null || (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) == null || (str2 = feedCardEventTrackInfo.businessInfo) == null) {
            str2 = "";
        }
        linkedHashMap.put("business_info", str2);
        linkedHashMap.put("is_pitaya", Boolean.FALSE);
        if (interfaceC1659530tB6 == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        Map mapLJIJI = LJIJI(aweme, interfaceC1659530tB6);
        if (mapLJIJI != null) {
            linkedHashMap.putAll(mapLJIJI);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap2.put("aweme_id", aid);
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        linkedHashMap2.put("group_id", aid2);
        FeedEventCardInfo feedEventCardInfo3 = aweme.feedEventCardInfo;
        if (feedEventCardInfo3 == null || (str3 = feedEventCardInfo3.businessId) == null) {
            str3 = "";
        }
        linkedHashMap2.put("business_id", str3);
        FeedEventCardInfo feedEventCardInfo4 = aweme.feedEventCardInfo;
        if (feedEventCardInfo4 != null && (feedCardTemplateInfo = feedEventCardInfo4.feedCardTemplate) != null && (jSONObject = FormatExtensionKtKt.toJSONObject(feedCardTemplateInfo)) != 0) {
            str4 = jSONObject;
        }
        linkedHashMap2.put("feed_card_template", str4);
        linkedHashMap2.put("client_template_data", FormatExtensionKtKt.toJSONObject(linkedHashMap));
        linkedHashMap2.put("from_pre_create", 0);
        linkedHashMap2.put("is_global_mute", Integer.valueOf(MuteModeService.LIZIZ.LIZIZ() ? 1 : 0));
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.isPad() && interfaceC1659530tB6 != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
            UIUtils uIUtils = UIUtils.INSTANCE;
            int iLIZIZ = C689430QuI.LIZIZ(uIUtils.getScreenWidth(activityP));
            int iLIZIZ2 = C689430QuI.LIZIZ(uIUtils.getScreenHeight(activityP));
            linkedHashMap2.put("feed_card_template_screen_width", Integer.valueOf(Math.min(iLIZIZ, iLIZIZ2)));
            linkedHashMap2.put("feed_card_template_screen_height", Integer.valueOf(Math.max(iLIZIZ, iLIZIZ2)));
        }
        return linkedHashMap2;
    }
}
