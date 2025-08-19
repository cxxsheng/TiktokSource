package kotlin.jvm.internal;

import X.C0R93;
import X.C753920Tb1;
import X.C754230TbW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask;
import com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask$run$4;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public class ALambdaS337S0300000_18 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS337S0300000_18 aLambdaS337S0300000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C754230TbW) aLambdaS337S0300000_18.l2).LIZLLL);
        sb.append(" index:");
        sb.append(iIntValue);
        sb.append(" failed");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((C754230TbW) aLambdaS337S0300000_18.l2).LIZIZ((BDImageUploader) aLambdaS337S0300000_18.l1);
        C754230TbW c754230TbW = (C754230TbW) aLambdaS337S0300000_18.l2;
        C754230TbW.LJ(c754230TbW, (BDImageInfo) aLambdaS337S0300000_18.l0, c754230TbW.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS337S0300000_18 aLambdaS337S0300000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index:");
        sb.append(iIntValue);
        sb.append(" fail,error:");
        sb.append(infoNotNull);
        C753920Tb1.LIZ(StringBuilderCache.release(sb));
        BDImageUploader bDImageUploader = ((ImageGroupPreUploadTask) aLambdaS337S0300000_18.l2).a;
        if (bDImageUploader != null) {
            bDImageUploader.cancelUpload();
        }
        BDImageUploader bDImageUploader2 = ((ImageGroupPreUploadTask) aLambdaS337S0300000_18.l2).a;
        if (bDImageUploader2 != null) {
            bDImageUploader2.close();
        }
        ImageGroupPreUploadTask$run$4.LIZIZ((C0R93) aLambdaS337S0300000_18.l1, (BDImageInfo) aLambdaS337S0300000_18.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS337S0300000_18(C754230TbW c754230TbW, BDImageUploader bDImageUploader, BDImageInfo bDImageInfo, int i) {
        super(2);
        this.$t = i;
        this.l2 = c754230TbW;
        this.l1 = bDImageUploader;
        this.l0 = bDImageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS337S0300000_18(ImageGroupPreUploadTask imageGroupPreUploadTask, BDImageInfo bDImageInfo, C0R93 c0r93, int i) {
        super(2);
        this.$t = i;
        this.l2 = imageGroupPreUploadTask;
        this.l0 = bDImageInfo;
        this.l1 = c0r93;
    }
}
