package com.ss.android.ugc.aweme.horizon.holder;

import X.AbstractC1663530tHY;
import X.AbstractC1663820tI1;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.holder.lynx.HorizonLynxViewHolder;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class HorizonShoppingLynxViewHolderConfig implements FeedHorizonHolderExt {
    public final HunterCachePool LIZ = new HunterCachePool(0, 3, 0);

    public static HorizonShoppingLynxViewHolderConfig LIZJ() {
        return new HorizonShoppingLynxViewHolderConfig();
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.IFeedExt
    public final String getId() {
        String name = HorizonShoppingLynxViewHolderConfig.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExt
    public final void LIZ(AbstractC1663530tHY holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExt
    public final AbstractC1663820tI1 onCreatePreloader(final CommonHorizonStruct item, final CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        return new AbstractC1663820tI1(item, params) { // from class: X.0tHf
            @Override // X.AbstractC1663820tI1
            public final void LIZ(Context context, C1664020tIL listener) {
                CommonHorizonStruct commonHorizonStruct;
                ImageUrlStruct urlStruct;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(listener, "listener");
                HorizonStruct horizonStruct = this.LIZ;
                JSONObject jSONObject = null;
                if ((horizonStruct instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) horizonStruct) != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
                    ImageExtraStruct imageExtraStruct = urlStruct.imageExtra;
                    if (imageExtraStruct != null) {
                        str = imageExtraStruct.cardSchema;
                        str2 = imageExtraStruct.cardData;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (str == null) {
                        new IllegalStateException("Schema is null");
                        listener.onFailed();
                    }
                    if (str2 != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(str2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryPreloadLynxItem schema:");
                    sb.append(str);
                    sb.append(" data:");
                    sb.append(str2);
                    ALog.d("HorizonLynxPreloader", StringBuilderCache.release(sb));
                    C1530330poi.LIZJ(str, jSONObject);
                    listener.onComplete();
                    return;
                }
                new IllegalStateException("UrlStruct is null");
                listener.onFailed();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExt
    public final HorizonLynxViewHolder LIZIZ(ViewGroup parent, CommonHorizonParams params) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(params, "params");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d161d, parent, false);
        HunterCachePool hunterCachePool = this.LIZ;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new HorizonLynxViewHolder(hunterCachePool, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.FeedHorizonHolderExt
    public final boolean isMeetCondition(CommonHorizonStruct item, int i, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(params, "params");
        ImageUrlStruct urlStruct = item.getUrlStruct();
        if (urlStruct != null && urlStruct.imageType == 2) {
            return true;
        }
        return false;
    }
}
