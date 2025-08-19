package kotlin.jvm.internal;

import X.C14GA;
import X.InterfaceC19929012rV;
import com.bytedance.imc.resource.impl.repository.ResoureRequestKt$doResourceRequest$1$1;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiCacheManager;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiUseCache;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS41S1101000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS41S1101000_40 aLambdaS41S1101000_40) {
        ((DVideoPreloadManager) aLambdaS41S1101000_40.l1).LIZLLL.LJJLJLI(aLambdaS41S1101000_40.i2, aLambdaS41S1101000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS41S1101000_40 aLambdaS41S1101000_40) {
        ((DVideoPreloadManager) aLambdaS41S1101000_40.l1).LIZLLL.LJJLIL(aLambdaS41S1101000_40.i2, aLambdaS41S1101000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S1101000_40 aLambdaS41S1101000_40) {
        ((InterfaceC19929012rV) ((ResoureRequestKt$doResourceRequest$1$1) aLambdaS41S1101000_40.l1).LIZ.l0).onFailed(aLambdaS41S1101000_40.i2, aLambdaS41S1101000_40.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S1101000_40 aLambdaS41S1101000_40) {
        if (((NoticeApiCacheManager) aLambdaS41S1101000_40.l1).LIZIZ.size() == ((C14GA) NoticeApiUseCache.LIZIZ.getValue()).LIZ()) {
            NoticeApiCacheManager noticeApiCacheManager = (NoticeApiCacheManager) aLambdaS41S1101000_40.l1;
            noticeApiCacheManager.LIZ.clear();
            noticeApiCacheManager.LIZIZ.clear();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addNewRspToCache:");
        sb.append(aLambdaS41S1101000_40.i2);
        IMLog.i("NoticeApiCacheManager", StringBuilderCache.release(sb));
        ((NoticeApiCacheManager) aLambdaS41S1101000_40.l1).LIZ.storeStringJustDisk(NoticeApiCacheManager.LIZIZ(aLambdaS41S1101000_40.i2), aLambdaS41S1101000_40.s0);
        ((NoticeApiCacheManager) aLambdaS41S1101000_40.l1).LIZIZ.add(Integer.valueOf(aLambdaS41S1101000_40.i2));
        NoticeApiCacheManager noticeApiCacheManager2 = (NoticeApiCacheManager) aLambdaS41S1101000_40.l1;
        Keva keva = noticeApiCacheManager2.LIZ;
        Set<Integer> set = noticeApiCacheManager2.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        keva.storeStringArray("key_group_list", (String[]) arrayList.toArray(new String[0]));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S1101000_40(NoticeApiCacheManager noticeApiCacheManager, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = noticeApiCacheManager;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S1101000_40(DVideoPreloadManager dVideoPreloadManager, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = dVideoPreloadManager;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S1101000_40(ResoureRequestKt$doResourceRequest$1$1 resoureRequestKt$doResourceRequest$1$1, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = resoureRequestKt$doResourceRequest$1$1;
        this.i2 = i;
        this.s0 = str;
    }
}
