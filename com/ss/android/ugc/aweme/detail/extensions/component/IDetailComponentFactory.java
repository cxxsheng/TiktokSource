package com.ss.android.ugc.aweme.detail.extensions.component;

import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "不推荐使用 SPI方式注入，如果你是全局通用能力，应该是框架调用你")
/* loaded from: classes12.dex */
public interface IDetailComponentFactory {
    boolean LIZ(FeedParam feedParam);

    List<String> LIZIZ();

    IDetailFeedComponent LIZJ(DetailFeedContext detailFeedContext);

    String getId();
}
