package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C04BC;
import X.C0GW1;
import X.C0R1W;
import X.C0R32;
import X.C0R42;
import X.C693790R3e;
import X.C698420RKz;
import X.C741100SvR;
import X.C742580Sxp;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecDataAdapter;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchRecItemViewHolder;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditComponent;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS36S0301000_16 extends Lambda implements Function1 {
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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((AlbumSearchRecItemViewHolder) ((RecyclerView.ViewHolder) aLambdaS36S0301000_16.l1)).h2().setImageBitmap(C04BC.LIZ(AlbumSearchRecItemViewHolder.d, bitmap));
        } else {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aLambdaS36S0301000_16.l1;
            AlbumSearchRecDataAdapter albumSearchRecDataAdapter = (AlbumSearchRecDataAdapter) aLambdaS36S0301000_16.l2;
            MyMediaModel myMediaModel = (MyMediaModel) aLambdaS36S0301000_16.l0;
            AlbumSearchRecItemViewHolder albumSearchRecItemViewHolder = (AlbumSearchRecItemViewHolder) viewHolder;
            GenericDraweeHierarchy hierarchy = albumSearchRecItemViewHolder.h2().getHierarchy();
            if (hierarchy != null) {
                hierarchy.setRoundingParams(RoundingParams.asCircle());
            }
            albumSearchRecDataAdapter.LLLLIL(albumSearchRecItemViewHolder, myMediaModel);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        VideoTextStickerEditComponent videoTextStickerEditComponent = new VideoTextStickerEditComponent(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        videoTextStickerEditComponent.afterInit$als_release(jUptimeMillis);
        return videoTextStickerEditComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0R32 c0r32 = new C0R32(aLambdaS36S0301000_16.i3, it, (EditRootScene) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c0r32.afterInit$als_release(jUptimeMillis);
        return c0r32;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C742580Sxp c742580Sxp = new C742580Sxp(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c742580Sxp.afterInit$als_release(jUptimeMillis);
        return c742580Sxp;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C693790R3e c693790R3e = new C693790R3e(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c693790R3e.afterInit$als_release(jUptimeMillis);
        return c693790R3e;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0R42 c0r42 = new C0R42(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c0r42.afterInit$als_release(jUptimeMillis);
        return c0r42;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C698420RKz c698420RKz = new C698420RKz(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c698420RKz.afterInit$als_release(jUptimeMillis);
        return c698420RKz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0R1W c0r1w = new C0R1W(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c0r1w.afterInit$als_release(jUptimeMillis);
        return c0r1w;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS36S0301000_16 aLambdaS36S0301000_16, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C741100SvR c741100SvR = new C741100SvR(aLambdaS36S0301000_16.i3, it, (AbstractC2274651Dts) aLambdaS36S0301000_16.l1);
        ((AlsComponentBuilder) aLambdaS36S0301000_16.l2).getClass();
        c741100SvR.afterInit$als_release(jUptimeMillis);
        return c741100SvR;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS36S0301000_16 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S0301000_16.invoke$1(kotlin.jvm.internal.ALambdaS36S0301000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS36S0301000_16 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS36S0301000_16.invoke$2(kotlin.jvm.internal.ALambdaS36S0301000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0301000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, EditRootScene editRootScene, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = editRootScene;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0301000_16(RecyclerView.ViewHolder viewHolder, AlbumSearchRecDataAdapter albumSearchRecDataAdapter, MyMediaModel myMediaModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = viewHolder;
        this.l2 = albumSearchRecDataAdapter;
        this.l0 = myMediaModel;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S0301000_16(AbsToolbarItemConfiguration absToolbarItemConfiguration, AbsToolbarItemConfiguration absToolbarItemConfiguration2, List<String> list, int i, CharSequence charSequence) {
        super(1);
        this.$t = charSequence;
        this.l2 = absToolbarItemConfiguration;
        this.l0 = absToolbarItemConfiguration2;
        this.i3 = list;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S0301000_16(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.i3 = i;
    }
}
