package com.ss.android.ugc.aweme.search.hubble;

import X.C03A8;
import X.C2335171GMe;
import X.C855730Xaq;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosDetailInterceptorPriority;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppSlidesDetailAutoPlayExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAppSlidesDetailMuteBGMExp;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class HubbleSlidesDetailServiceImpl implements ISlidesDetailService {
    public static final C2335171GMe Companion = new Object() { // from class: X.1GMe
    };
    public final Lazy accountUserService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(823));

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public C03A8 getAutoPlayInterceptor() {
        return new C03A8() { // from class: X.1GMd
            @Override // X.C03A8
            public final PhotosDetailInterceptorPriority priority() {
                return PhotosDetailInterceptorPriority.SearchC2AutoPlay;
            }

            @Override // X.C03A8
            public final boolean LIZIZ(SlidesStartContext startContext) {
                Intrinsics.checkNotNullParameter(startContext, "startContext");
                return this.LIZ.isAutoPlayABTest(startContext);
            }

            @Override // X.C03A8
            public final void LIZ(SlidesStartContext startContext) {
                Intrinsics.checkNotNullParameter(startContext, "startContext");
                startContext.LIZLLL.LIZIZ(false);
                ALog.d("ISlidesDetailService", "自动播拦截 setChangeMuteBGMWithAutoPlay(false)");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public C03A8 getMuteBGMInterceptor() {
        return new C03A8() { // from class: X.1GMc
            @Override // X.C03A8
            public final PhotosDetailInterceptorPriority priority() {
                return PhotosDetailInterceptorPriority.SearchC2MuteBGM;
            }

            @Override // X.C03A8
            public final boolean LIZIZ(SlidesStartContext startContext) {
                Intrinsics.checkNotNullParameter(startContext, "startContext");
                this.LIZ.reportALog("Origin params:", startContext);
                return this.LIZ.isMuteBGMABTest(startContext);
            }

            @Override // X.C03A8
            public final void LIZ(SlidesStartContext startContext) {
                Intrinsics.checkNotNullParameter(startContext, "startContext");
                startContext.LIZLLL.setOptMuteBGM(Boolean.valueOf(this.LIZ.getMuteStatus()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("静音拦截 setOptMuteBGM(");
                sb.append(this.LIZ.getMuteStatus());
                sb.append(')');
                ALog.d("ISlidesDetailService", StringBuilderCache.release(sb));
            }
        };
    }

    private final IAccountUserService getAccountUserService() {
        return (IAccountUserService) this.accountUserService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public boolean enableMute() {
        return ((SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig) SearchAppSlidesDetailMuteBGMExp.LIZIZ.getValue()).getEnable();
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public boolean getMuteStatus() {
        String curUserId;
        boolean z = false;
        if (!enableMute()) {
            return false;
        }
        IAccountUserService accountUserService = getAccountUserService();
        if (accountUserService == null || (curUserId = accountUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_slides_detail_mute");
        sb.append(curUserId);
        if (c855730Xaq.LIZ(1, StringBuilderCache.release(sb)) == 1) {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getMuteStatus isOpen=");
        sb2.append(z);
        ALog.d("ISlidesDetailService", StringBuilderCache.release(sb2));
        return z;
    }

    private final boolean isHubbleInner(SlidesStartContext slidesStartContext) {
        if (Intrinsics.areEqual(slidesStartContext.LIZJ, "homepage_search_home") && Intrinsics.areEqual(slidesStartContext.LIZLLL.LIZ.getString("enter_method"), "more_caption")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.hubble.ISlidesDetailService
    public void setMuteStatue(boolean z) {
        String curUserId;
        if (!enableMute()) {
            return;
        }
        IAccountUserService accountUserService = getAccountUserService();
        if (accountUserService == null || (curUserId = accountUserService.getCurUserId()) == null) {
            curUserId = "";
        }
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_slides_detail_mute");
        sb.append(curUserId);
        c855730Xaq.LIZLLL(z ? 1 : 0, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setMuteStatue isOpen=");
        sb2.append(z);
        ALog.d("ISlidesDetailService", StringBuilderCache.release(sb2));
    }

    public final boolean isAutoPlayABTest(SlidesStartContext slidesStartContext) {
        ArrayList<SearchAppSlidesDetailAutoPlayExp.EnterFromAutoPlayInfo> enterFromList;
        SearchAppSlidesDetailAutoPlayExp.EnterFromAutoPlayInfo next;
        Lazy lazy = SearchAppSlidesDetailAutoPlayExp.LIZIZ;
        if (!((SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig) lazy.getValue()).getEnable() || (enterFromList = ((SearchAppSlidesDetailAutoPlayExp.SearchAppSlidesDetailAutoPlayConfig) lazy.getValue()).getEnterFromList()) == null || isHubbleInner(slidesStartContext)) {
            return false;
        }
        String str = slidesStartContext.LIZJ;
        Iterator<SearchAppSlidesDetailAutoPlayExp.EnterFromAutoPlayInfo> it = enterFromList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getEnterFrom(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SearchAppSlidesDetailAutoPlayExp.EnterFromAutoPlayInfo enterFromAutoPlayInfo = next;
        if (enterFromAutoPlayInfo == null) {
            return false;
        }
        if (!enterFromAutoPlayInfo.isCheckColumnType()) {
            return true;
        }
        String string = slidesStartContext.LIZLLL.LIZ.getString("page_data_prefix_search_params");
        if (string == null || StringsKt__StringsKt.indexOf$default((CharSequence) string, "\"column_type\":\"dual\"", 0, false, 6, (Object) null) == -1) {
            return false;
        }
        return true;
    }

    public final boolean isMuteBGMABTest(SlidesStartContext slidesStartContext) {
        ArrayList<SearchAppSlidesDetailMuteBGMExp.EnterFromMuteBGMCInfo> enterFromList;
        SearchAppSlidesDetailMuteBGMExp.EnterFromMuteBGMCInfo next;
        Lazy lazy = SearchAppSlidesDetailMuteBGMExp.LIZIZ;
        if (!((SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig) lazy.getValue()).getEnable() || (enterFromList = ((SearchAppSlidesDetailMuteBGMExp.SearchAppSlidesDetailMuteBGMConfig) lazy.getValue()).getEnterFromList()) == null || isHubbleInner(slidesStartContext)) {
            return false;
        }
        String str = slidesStartContext.LIZJ;
        Iterator<SearchAppSlidesDetailMuteBGMExp.EnterFromMuteBGMCInfo> it = enterFromList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getEnterFrom(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SearchAppSlidesDetailMuteBGMExp.EnterFromMuteBGMCInfo enterFromMuteBGMCInfo = next;
        if (enterFromMuteBGMCInfo == null) {
            return false;
        }
        if (!enterFromMuteBGMCInfo.isCheckColumnType()) {
            return true;
        }
        String string = slidesStartContext.LIZLLL.LIZ.getString("page_data_prefix_search_params");
        if (string == null || StringsKt__StringsKt.indexOf$default((CharSequence) string, "\"column_type\":\"dual\"", 0, false, 6, (Object) null) == -1) {
            return false;
        }
        return true;
    }

    public final void reportALog(String str, SlidesStartContext slidesStartContext) {
        Boolean boolValueOf;
        Bundle bundle = slidesStartContext.LIZLLL.LIZ;
        if (bundle.containsKey("bgm_mute")) {
            boolValueOf = Boolean.valueOf(bundle.getBoolean("bgm_mute", false));
        } else {
            boolValueOf = null;
        }
        boolean z = bundle.getBoolean("enable_photo_auto_play", true);
        boolean z2 = bundle.getBoolean("change_bgm_mute_with_photo_auto_play", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" muteBGM=");
        sb.append(boolValueOf);
        sb.append(" autoPlay=");
        sb.append(z);
        sb.append(" muteBGMWithAutoPlay=");
        sb.append(z2);
        ALog.d("ISlidesDetailService", StringBuilderCache.release(sb));
    }
}
