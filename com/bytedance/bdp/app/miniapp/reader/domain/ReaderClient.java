package com.bytedance.bdp.app.miniapp.reader.domain;

import X.AbstractC2222311Bre;
import X.AbstractC2222411Bro;
import X.C2222271Bra;
import X.C2222521Brz;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.domain.storage.IDataStorage;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.reader.BdpReader;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ReaderClient {
    public C2222271Bra LIZ;
    public PageFactory LIZIZ;
    public ReaderEventListener LIZJ;
    public String LIZLLL;
    public C2222521Brz LJ;
    public boolean LJFF;
    public int LJI;
    public boolean LJII;

    public final void LIZ() {
        BdpLogger.d("ReaderClient", "onInvalidate");
        PageFactory pageFactory = this.LIZIZ;
        if (pageFactory != null) {
            pageFactory.LJIIZILJ();
        }
    }

    public final void LIZJ() {
        AbstractC2222311Bre currentPage;
        if (this.LJ == null && this.LIZLLL != null) {
            C2222271Bra c2222271Bra = this.LIZ;
            if (c2222271Bra != null) {
                currentPage = c2222271Bra.getCurrentPage();
            } else {
                currentPage = null;
            }
            if (currentPage instanceof AbstractC2222411Bro) {
                BdpLogger.i("ReaderClient", "renderWithCurrentProgress: currentPage is null, update from ContentReaderPage");
                String str = this.LIZLLL;
                Intrinsics.checkNotNull(str);
                this.LJ = new C2222521Brz(str, currentPage.getContentId(), ((AbstractC2222411Bro) currentPage).getComposedPage().LIZIZ.getFirst());
            } else if (currentPage != null) {
                BdpLogger.i("ReaderClient", "renderWithCurrentProgress: currentPage is null, update from IReaderPage");
                String str2 = this.LIZLLL;
                Intrinsics.checkNotNull(str2);
                this.LJ = new C2222521Brz(str2, currentPage.getContentId(), 0);
            }
        }
        if (this.LJ == null) {
            BdpLogger.e("ReaderClient", "renderWithCurrentProgress failed, currentProgress is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderWithCurrentProgress: ");
        sb.append(this.LJ);
        BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
        C2222521Brz c2222521Brz = this.LJ;
        Intrinsics.checkNotNull(c2222521Brz);
        String str3 = c2222521Brz.LIZ;
        C2222521Brz c2222521Brz2 = this.LJ;
        Intrinsics.checkNotNull(c2222521Brz2);
        String str4 = c2222521Brz2.LIZIZ;
        C2222521Brz c2222521Brz3 = this.LJ;
        Intrinsics.checkNotNull(c2222521Brz3);
        LIZIZ(str3, str4, c2222521Brz3.LIZJ, false, new BdpReader.Callback() { // from class: X.1Bsq
            @Override // com.tt.miniapp.reader.BdpReader.Callback
            public final void onFail(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.tt.miniapp.reader.BdpReader.Callback
            public final void onSuccess(JSONObject jSONObject) {
            }
        });
    }

    public final void LIZIZ(String bookId, String chapterId, int i, boolean z, BdpReader.Callback callback) {
        IDataStorage iDataStorage;
        String str;
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderChapter: bookId=");
        sb.append(bookId);
        sb.append(", chapterId=");
        sb.append(chapterId);
        sb.append(", openAtOffset=");
        sb.append(i);
        sb.append(", forceReload=");
        sb.append(z);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZ);
        BdpLogger.i("ReaderClient", StringBuilderCache.release(sb));
        if (z || ((str = this.LIZLLL) != null && !Intrinsics.areEqual(str, bookId))) {
            LIZ();
        }
        this.LIZLLL = bookId;
        PageFactory pageFactory = this.LIZIZ;
        if (pageFactory != null) {
            pageFactory.LJ = bookId;
        }
        PageFactory pageFactory2 = this.LIZIZ;
        if (pageFactory2 != null) {
            pageFactory2.LJI = chapterId;
            pageFactory2.LJII = Integer.valueOf(i);
        }
        PageFactory pageFactory3 = this.LIZIZ;
        if (pageFactory3 != null && (iDataStorage = pageFactory3.LIZIZ) != null && iDataStorage.getChapterMetaById(bookId, chapterId) != null) {
            this.LJI++;
            BdpPool.postMain(new ALambdaS221S1100000_47(this, chapterId, 5));
            callback.onSuccess(new JSONObject());
        } else {
            BdpLogger.e("ReaderClient", "renderChapter: chapter meta not found");
            callback.onFail(5, "chapter meta not found");
        }
    }
}
