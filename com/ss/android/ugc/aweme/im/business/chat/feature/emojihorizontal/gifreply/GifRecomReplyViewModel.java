package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply;

import X.C1734260v7d;
import X.C1734300v7h;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class GifRecomReplyViewModel extends ListViewModel<GifReplyBean> {
    public static Long n;
    public static final Lazy<LruCache<Long, C1734260v7d>> o = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(335));
    public Message e;
    public String f;
    public SessionInfo g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(338));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(340));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(337));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(339));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(336));

    /* renamed from: m, reason: collision with root package name */
    public String f10458m = "";

    public final C1734300v7h kl1() {
        return (C1734300v7h) this.h.getValue();
    }
}
