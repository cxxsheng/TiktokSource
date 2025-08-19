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
import com.ss.android.ugc.aweme.emoji.clonex.CloneXEmojiManager;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.ReplyCloneXNetFetcher;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.ErrorCloneXEmoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReplyCloneXNetFetcher extends AbstractC1743300vMD<CloneXEmojiRawData> {
    public static final long LJIIIIZZ = (long) (C0LKU.LIZ().LJ() * 1000);
    public static final int LJIIIZ = C0LKU.LIZ().LIZJ();
    public final List<String> LIZIZ;
    public final Set<Function1<List<? extends CloneXEmoji>, Unit>> LIZJ;
    public String LIZLLL;
    public final int LJ;
    public final WeakHandler LJFF;
    public State LJI;
    public Disposable LJII;

    @Override // X.AbstractC1743300vMD
    public final void LIZIZ() {
        String string = C1739920vGl.LIZ().LIZ.getString("xmoji_fast_reply_eTag", "");
        this.LIZLLL = string;
        LIZLLL(string);
    }

    public final void LJFF() {
        if (this.LJ < LJIIIZ) {
            this.LJFF.postDelayed(new Runnable() { // from class: X.0vMJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ReplyCloneXNetFetcher replyCloneXNetFetcher = this.a;
                    replyCloneXNetFetcher.LIZLLL(replyCloneXNetFetcher.LIZLLL);
                }
            }, LJIIIIZZ);
        } else {
            LJ();
        }
    }

    public final void LJ() {
        List<? extends CloneXEmoji> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ErrorCloneXEmoji[]{new ErrorCloneXEmoji(), new ErrorCloneXEmoji(), new ErrorCloneXEmoji()});
        Iterator<Function1<List<? extends CloneXEmoji>, Unit>> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(listListOf);
        }
    }

    @Override // X.AbstractC1743300vMD
    public final void LIZ(CloneXEmojiRawData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplyCloneXNetFetcher(C1740930vIO dataProvider) {
        super(dataProvider);
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZIZ = new ArrayList();
        this.LIZJ = new LinkedHashSet();
        this.LJ = -1;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0vMR
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "ReplyCloneXNetFetcher_<init>_weakHandler");
        this.LJFF = weakHandler;
        this.LJI = State.RUNNABLE;
    }

    public final List<CloneXEmoji> LIZJ(List<? extends CloneXEmoji> list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((CloneXEmoji) next2).getStickerId(), next)) {
                        if (next2 != null) {
                            arrayList.add(next2);
                        }
                    }
                }
            }
        }
        CloneXEmojiManager.a.getClass();
        return arrayList.subList(0, CloneXEmojiManager.c);
    }

    public final void LIZLLL(String str) {
        int size = ((ArrayList) this.LIZIZ).size();
        int i = 0;
        String strRelease = "";
        for (String str2 : this.LIZIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str3 = str2;
            if (i < size - 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(str3);
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(str3);
                strRelease = StringBuilderCache.release(sb2);
            }
            i = i2;
        }
        this.LJI = State.RUNNABLE;
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        if (str == null) {
            str = "";
        }
        this.LJII = emojiApi.getActionBarCloneXEmojis(str, strRelease, Boolean.FALSE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 13), 5), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(309), 5));
    }
}
