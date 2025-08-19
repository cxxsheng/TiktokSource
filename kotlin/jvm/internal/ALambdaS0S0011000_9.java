package kotlin.jvm.internal;

import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S0011000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0011000_9 aLambdaS0S0011000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS0S0011000_9.i1);
        if (aLambdaS0S0011000_9.z0) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "image";
        }
        creativeMobEvent.appendParam("type", str);
        creativeMobEvent.appendParam("extra_msg", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0011000_9 aLambdaS0S0011000_9, Object obj) {
        String str;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(15);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_TICK);
        if (aLambdaS0S0011000_9.z0) {
            str = String.format("最多可选择%d张图片", Arrays.copyOf(new Object[]{Integer.valueOf(aLambdaS0S0011000_9.i1)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "请选择一张图片";
        }
        album.setHintText(str);
        album.setRequestCode(10005);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0011000_9 aLambdaS0S0011000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS0S0011000_9(aLambdaS0S0011000_9.z0, aLambdaS0S0011000_9.i1, 0)));
        creation.setBizData(CreationDslKt.bizData(AFLambdaS362S0000000_9.get$arr$(113)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS1S0011000_38(aLambdaS0S0011000_9.z0, aLambdaS0S0011000_9.i1, 4)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(274)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0011000_9(boolean z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.z0 = z;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0011000_9(int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.z0 = z;
    }
}
