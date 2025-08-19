package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0SFV;
import X.C2268221DjV;
import X.C717570Rya;
import X.C717580Ryb;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.ecommerce.edit.preview.ECommerceScaleStateChanged;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelComponent;
import com.ss.android.ugc.gamora.editor.sticker.core.image.ImageEditStickerComponent;
import com.ss.android.vesdk.VEUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS37S0301000_17 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        VideoEditPageMobHelper.LJJLIIIJLJLI(aLambdaS37S0301000_17.i3, (VideoPublishEditModel) aLambdaS37S0301000_17.l1, (Intent) aLambdaS37S0301000_17.l0, (VEUtils.VEVideoFileInfo) ((Optional) obj).orNull(), null, (C0SFV) aLambdaS37S0301000_17.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        ECommerceScaleStateChanged scaleVideo = (ECommerceScaleStateChanged) obj;
        Intrinsics.checkNotNullParameter(scaleVideo, "$this$scaleVideo");
        ALambdaS109S0201000_17 aLambdaS109S0201000_17 = new ALambdaS109S0201000_17((Ref.BooleanRef) aLambdaS37S0301000_17.l1, (C717570Rya) aLambdaS37S0301000_17.l2, aLambdaS37S0301000_17.i3, 0);
        scaleVideo.getClass();
        scaleVideo.LIZ = aLambdaS109S0201000_17;
        scaleVideo.LIZIZ = new ALambdaS63S0301000_17((Ref.BooleanRef) aLambdaS37S0301000_17.l1, (C717570Rya) aLambdaS37S0301000_17.l2, aLambdaS37S0301000_17.i3, (Ref.BooleanRef) aLambdaS37S0301000_17.l0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        ECommerceScaleStateChanged scaleVideo = (ECommerceScaleStateChanged) obj;
        Intrinsics.checkNotNullParameter(scaleVideo, "$this$scaleVideo");
        ALambdaS109S0201000_17 aLambdaS109S0201000_17 = new ALambdaS109S0201000_17((Ref.BooleanRef) aLambdaS37S0301000_17.l1, (C717580Ryb) aLambdaS37S0301000_17.l2, aLambdaS37S0301000_17.i3, 1);
        scaleVideo.getClass();
        scaleVideo.LIZ = aLambdaS109S0201000_17;
        scaleVideo.LIZIZ = new ALambdaS63S0301000_17((Ref.BooleanRef) aLambdaS37S0301000_17.l1, (C717580Ryb) aLambdaS37S0301000_17.l2, aLambdaS37S0301000_17.i3, (Ref.BooleanRef) aLambdaS37S0301000_17.l0, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniTagPanelComponent infiniTagPanelComponent = new InfiniTagPanelComponent(aLambdaS37S0301000_17.i3, it, (AbstractC2274651Dts) aLambdaS37S0301000_17.l1);
        ((AlsComponentBuilder) aLambdaS37S0301000_17.l2).getClass();
        infiniTagPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniTagPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniTagPanelComponent infiniTagPanelComponent = new InfiniTagPanelComponent(aLambdaS37S0301000_17.i3, it, (AbstractC2274651Dts) aLambdaS37S0301000_17.l1);
        ((AlsComponentBuilder) aLambdaS37S0301000_17.l2).getClass();
        infiniTagPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniTagPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ImageEditStickerComponent imageEditStickerComponent = new ImageEditStickerComponent(it, (AbstractC2274651Dts) aLambdaS37S0301000_17.l1, aLambdaS37S0301000_17.i3);
        ((AlsComponentBuilder) aLambdaS37S0301000_17.l2).getClass();
        imageEditStickerComponent.afterInit$als_release(jUptimeMillis);
        return imageEditStickerComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS37S0301000_17 aLambdaS37S0301000_17, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniEditTextPanelComponent infiniEditTextPanelComponentLJFF = C2268221DjV.LIZ().LJJIIJ().LJFF(aLambdaS37S0301000_17.i3, it, (AbstractC2274651Dts) aLambdaS37S0301000_17.l1);
        ((AlsComponentBuilder) aLambdaS37S0301000_17.l2).getClass();
        AlsComponentBuilder.LIZ(infiniEditTextPanelComponentLJFF, jUptimeMillis);
        return infiniEditTextPanelComponentLJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0301000_17(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0301000_17(Ref.BooleanRef booleanRef, C717580Ryb c717580Ryb, int i, Ref.BooleanRef booleanRef2, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = booleanRef;
        this.l2 = c717580Ryb;
        this.i3 = i;
        this.l0 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0301000_17(Ref.BooleanRef booleanRef, C717570Rya c717570Rya, int i, Ref.BooleanRef booleanRef2, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = booleanRef;
        this.l2 = c717570Rya;
        this.i3 = i;
        this.l0 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S0301000_17(int i, VideoPublishEditModel videoPublishEditModel, Intent intent, C0SFV c0sfv, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l1 = videoPublishEditModel;
        this.l0 = intent;
        this.l2 = c0sfv;
    }
}
