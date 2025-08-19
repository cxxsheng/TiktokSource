package com.ss.android.ugc.aweme.trade.goods.share;

import X.AbstractC20673315oG;
import X.C1280360jJX;
import X.C20662215mT;
import X.C20682115pg;
import X.C20687115qU;
import X.C20688115qe;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsShareHandle {
    public final Activity LIZ;
    public final C20687115qU LIZIZ;
    public final C20688115qe LIZJ;
    public final Map<String, String> LIZLLL;
    public final String LJ;
    public final String LJFF;

    public static CommandSharePlatformChannel LIZ(IntentChannel intentChannel, GoodsSharePackage goodsSharePackage) {
        return new CommandSharePlatformChannel(45, goodsSharePackage, intentChannel, (C20662215mT) null, GoodsShareCommandParams.INSTANCE);
    }

    public static final class JsbShareImChannel extends ForwardChannel {
        public final GoodsSharePackage b;
        public final String c;
        public final BaseCommonJavaMethod.IReturn d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsbShareImChannel(InterfaceC1094210eTI channel, GoodsSharePackage sharePackage) {
            super(channel);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            this.b = sharePackage;
            this.c = null;
            this.d = null;
        }

        @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
        public final boolean LJI(Context context, AbstractC20673315oG content) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(context, "context");
            C20682115pg.LIZ(C1280360jJX.LIZIZ(context), this.b, this.c, this.d, null);
            return true;
        }
    }

    public GoodsShareHandle(Activity activity, C20687115qU shareInfo, C20688115qe btnInfo, Map<String, String> map, String str, String traceSessionId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(btnInfo, "btnInfo");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        this.LIZ = activity;
        this.LIZIZ = shareInfo;
        this.LIZJ = btnInfo;
        this.LIZLLL = map;
        this.LJ = str;
        this.LJFF = traceSessionId;
    }
}
