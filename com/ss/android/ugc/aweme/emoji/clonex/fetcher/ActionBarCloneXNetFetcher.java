package com.ss.android.ugc.aweme.emoji.clonex.fetcher;

import X.AbstractC1743300vMD;
import X.C0LKU;
import X.C1739920vGl;
import X.C1740930vIO;
import Y.AConsumerS121S0100000_34;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.ActionBarCloneXNetFetcher;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ActionBarCloneXNetFetcher extends AbstractC1743300vMD<CloneXEmojiRawData> {
    public static final long LJFF = (long) (C0LKU.LIZ().LJ() * 1000);
    public static final int LJI = C0LKU.LIZ().LIZJ();
    public final List<String> LIZIZ;
    public String LIZJ;
    public final int LIZLLL;
    public final WeakHandler LJ;

    @Override // X.AbstractC1743300vMD
    public final void LIZIZ() {
        String string = C1739920vGl.LIZ().LIZ.getString("xmoji_actionBar_eTag", "");
        this.LIZJ = string;
        LIZJ(string);
    }

    public final void LIZLLL() {
        if (this.LIZLLL < LJI) {
            this.LJ.postDelayed(new Runnable() { // from class: X.0vMI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ActionBarCloneXNetFetcher actionBarCloneXNetFetcher = this.a;
                    actionBarCloneXNetFetcher.LIZJ(actionBarCloneXNetFetcher.LIZJ);
                }
            }, LJFF);
        } else {
            IMLog.i("请求错误");
        }
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZ(CloneXEmojiRawData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void LIZJ(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.LIZIZ);
        int size = linkedHashSet.size();
        Iterator it = linkedHashSet.iterator();
        String strRelease = "";
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) next;
            if (i < size - 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(str2);
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
            i = i2;
        }
        EmojiApiUtil.LIZ.getActionBarCloneXEmojis(str, strRelease, Boolean.TRUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 10), 4), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(308), 4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarCloneXNetFetcher(C1740930vIO dataProvider, List stickerIds) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(stickerIds, "stickerIds");
        this.LIZIZ = stickerIds;
        this.LIZLLL = -1;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0vMO
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "ActionBarCloneXNetFetcher_<init>_weakHandler");
        this.LJ = weakHandler;
    }
}
