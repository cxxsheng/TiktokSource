package kotlin.jvm.internal;

import X.AbstractC1868520ycB;
import X.C0URP;
import X.C1868540ycD;
import X.C2398109Lc;
import android.net.Uri;
import android.view.View;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt$handleEvent$$inlined$forEach$lambda$1$1;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.ss.android.ugc.aweme.ml.video.performance.image.LVImageLoaderMonitorVM;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes32.dex */
public class ALambdaS16S0600000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0600000_37 aLambdaS16S0600000_37) {
        ((Card) aLambdaS16S0600000_37.l0).LJIIIZ(new BuildViewTreeTaskKt$handleEvent$$inlined$forEach$lambda$1$1(aLambdaS16S0600000_37, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0600000_37 aLambdaS16S0600000_37) throws JSONException {
        int width;
        View view = (View) aLambdaS16S0600000_37.l4;
        int height = 0;
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        View view2 = (View) aLambdaS16S0600000_37.l4;
        if (view2 != null) {
            height = view2.getHeight();
        }
        Map map = (Map) aLambdaS16S0600000_37.l0;
        map.put("view_width", Integer.valueOf(width));
        map.put("view_height", Integer.valueOf(height));
        if (((ImageInfo) aLambdaS16S0600000_37.l1).getWidth() > 0 && ((ImageInfo) aLambdaS16S0600000_37.l1).getHeight() > 0) {
            if (width / ((ImageInfo) aLambdaS16S0600000_37.l1).getWidth() <= 3 && height / ((ImageInfo) aLambdaS16S0600000_37.l1).getHeight() <= 3) {
                C0URP c0urp = ((LVImageLoaderMonitorVM) aLambdaS16S0600000_37.l5).Yk1().get(((Uri) aLambdaS16S0600000_37.l3).toString());
                if (c0urp != null) {
                    LVImageLoaderMonitorVM lVImageLoaderMonitorVM = (LVImageLoaderMonitorVM) aLambdaS16S0600000_37.l5;
                    C2398109Lc c2398109Lc = (C2398109Lc) aLambdaS16S0600000_37.l2;
                    ImageInfo imageInfo = (ImageInfo) aLambdaS16S0600000_37.l1;
                    Map map2 = (Map) aLambdaS16S0600000_37.l0;
                    String scene = c2398109Lc.LIZ.getScene();
                    long jCurrentTimeMillis = System.currentTimeMillis() - c0urp.LIZ;
                    int i = imageInfo.LIZJ;
                    lVImageLoaderMonitorVM.getClass();
                    LVImageLoaderMonitorVM.al1(scene, jCurrentTimeMillis, 0, i, c2398109Lc, map2);
                }
                ((LVImageLoaderMonitorVM) aLambdaS16S0600000_37.l5).Yk1().remove(((Uri) aLambdaS16S0600000_37.l3).toString());
            } else {
                ((LVImageLoaderMonitorVM) aLambdaS16S0600000_37.l5).Zk1(((Uri) aLambdaS16S0600000_37.l3).toString(), new Exception("without resize"), (C2398109Lc) aLambdaS16S0600000_37.l2);
            }
        } else {
            ((LVImageLoaderMonitorVM) aLambdaS16S0600000_37.l5).Zk1(((Uri) aLambdaS16S0600000_37.l3).toString(), new Exception("imageInfo width or height <= 0"), (C2398109Lc) aLambdaS16S0600000_37.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S0600000_37(View view, View view2, Map<String, Object> map, ImageInfo imageInfo, LVImageLoaderMonitorVM lVImageLoaderMonitorVM, Uri uri, C2398109Lc c2398109Lc) {
        super(0);
        this.$t = c2398109Lc;
        this.l4 = view;
        this.l0 = view2;
        this.l1 = map;
        this.l5 = imageInfo;
        this.l3 = lVImageLoaderMonitorVM;
        this.l2 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0600000_37(Map.Entry entry, AbstractC1868520ycB abstractC1868520ycB, NodeHolder nodeHolder, Card card, EvilStretchNode evilStretchNode, C1868540ycD c1868540ycD, int i) {
        super(0);
        this.$t = i;
        this.l3 = entry;
        this.l5 = abstractC1868520ycB;
        this.l1 = nodeHolder;
        this.l0 = card;
        this.l2 = evilStretchNode;
        this.l4 = c1868540ycD;
    }
}
