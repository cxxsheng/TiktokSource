package kotlin.jvm.internal;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class ALambdaS16S1200100_13 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1200100_13 aLambdaS16S1200100_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readBitmap from : ");
        ImageEditHelper imageEditHelper = (ImageEditHelper) aLambdaS16S1200100_13.l2;
        String str = aLambdaS16S1200100_13.s0;
        imageEditHelper.getClass();
        sb.append(ImageEditHelper.LJI(str));
        sb.append(", got ");
        sb.append(((Bitmap) aLambdaS16S1200100_13.l1).getWidth());
        sb.append('x');
        sb.append(((Bitmap) aLambdaS16S1200100_13.l1).getHeight());
        sb.append(", costs ");
        sb.append(System.currentTimeMillis() - aLambdaS16S1200100_13.j3);
        sb.append("ms");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1200100_13 aLambdaS16S1200100_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBitmap success ");
        sb.append(((ImageEditHelper) aLambdaS16S1200100_13.l2).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS16S1200100_13.l1).a));
        sb.append(" costs ");
        sb.append(System.currentTimeMillis() - aLambdaS16S1200100_13.j3);
        sb.append("ms, to: ");
        ImageEditHelper imageEditHelper = (ImageEditHelper) aLambdaS16S1200100_13.l2;
        String str = aLambdaS16S1200100_13.s0;
        imageEditHelper.getClass();
        sb.append(ImageEditHelper.LJI(str));
        sb.append(", size: ");
        sb.append(new File(aLambdaS16S1200100_13.s0).length() / 1024);
        sb.append("KB");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S1200100_13 aLambdaS16S1200100_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBitmap failed ");
        sb.append(((ImageEditHelper) aLambdaS16S1200100_13.l2).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS16S1200100_13.l1).a));
        sb.append(" costs ");
        sb.append(System.currentTimeMillis() - aLambdaS16S1200100_13.j3);
        sb.append("ms, to: ");
        ImageEditHelper imageEditHelper = (ImageEditHelper) aLambdaS16S1200100_13.l2;
        String str = aLambdaS16S1200100_13.s0;
        imageEditHelper.getClass();
        sb.append(ImageEditHelper.LJI(str));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1200100_13(ImageEditHelper imageEditHelper, ImageEditHelper.Previews.Preview preview, long j, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = imageEditHelper;
        this.l1 = preview;
        this.j3 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1200100_13(ImageEditHelper imageEditHelper, String str, Bitmap bitmap, long j, int i) {
        super(0);
        this.$t = i;
        this.l2 = imageEditHelper;
        this.s0 = str;
        this.l1 = bitmap;
        this.j3 = j;
    }
}
