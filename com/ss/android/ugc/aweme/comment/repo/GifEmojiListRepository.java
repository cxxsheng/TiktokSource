package com.ss.android.ugc.aweme.comment.repo;

import X.C2360981HNl;
import X.C2361001HNn;
import X.C346000Dad;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.api.GifEmojiApi;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.model.GifEmojiResponse;
import com.ss.android.ugc.aweme.comment.model.StickerBean;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS400S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GifEmojiListRepository extends Repository {
    public final C2361001HNn a;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1HNn, com.bytedance.jedi.model.fetcher.IFetcher] */
    public GifEmojiListRepository() {
        ?? r3 = new AbstractFetcher<C2360981HNl, List<? extends GifEmoji>, C2360981HNl, GifEmojiResponse>() { // from class: X.1HNn
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<GifEmojiResponse> requestActual(C2360981HNl c2360981HNl) {
                boolean z;
                int i;
                Observable<GifEmojiResponse> observableLIZ;
                C2360981HNl req = c2360981HNl;
                Intrinsics.checkNotNullParameter(req, "req");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request proxy is null: ");
                int gender = 0;
                if (req.LJ == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                ALog.d("gif_recommend_panel_show", StringBuilderCache.release(sb));
                User curUser = AccountProxyService.userService().getCurUser();
                InterfaceC2361011HNo interfaceC2361011HNo = req.LJ;
                if (interfaceC2361011HNo == null || (observableLIZ = interfaceC2361011HNo.LIZ(req)) == null) {
                    GifEmojiApi.LIZ.getClass();
                    GifEmojiApi value = GifEmojiApi.Companion.LIZIZ.getValue();
                    String str = req.LIZ;
                    int i2 = req.LIZIZ;
                    String str2 = req.LIZLLL;
                    String str3 = req.LIZJ;
                    if (curUser != null) {
                        i = curUser.recommendAgeStage;
                        gender = curUser.getGender();
                    } else {
                        i = 0;
                    }
                    Observable<GifEmojiResponse> observableSubscribeOn = value.searchGifEmoji(str, i2, str2, str3, "", "", "", "", "", "", "", i, gender).subscribeOn(Schedulers.io());
                    Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                    return observableSubscribeOn;
                }
                return observableLIZ;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                List<GifEmoji> stickerList;
                GifEmojiResponse resp = (GifEmojiResponse) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                StickerBean stickers = resp.getStickers();
                if (stickers == null || (stickerList = stickers.getStickerList()) == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return stickerList;
            }
        };
        this.a = r3;
        keySyncTo((IFetcher) r3, new C346000Dad<String, GifEmoji>() { // from class: X.0Daf
        }, new ALambdaS400S0000000_42(0));
    }
}
