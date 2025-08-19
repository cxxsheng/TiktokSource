package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.text_read;

import X.C680150QfK;
import X.C680170QfM;
import X.C732860Si9;
import X.InterfaceC742370SxU;
import android.widget.ImageView;
import com.bytedance.GamoraAlsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class FlashMobReadHelper {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final FlashMobStickerEditScene LIZ;
    public final Lazy LIZIZ;
    public final C680150QfK LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;

    public final IEditPageEventsDelegate LIZ() {
        return (IEditPageEventsDelegate) this.LIZJ.getValue(this, LJI[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FlashMobReadHelper.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        LJI = new KProperty[]{propertyReference1Impl};
    }

    public final boolean LIZIZ() {
        if (((C732860Si9) this.LJ.getValue()).LJIL && !LIZ().LIZLLL().LJLLILLLL().LIZLLL()) {
            if (!LIZ().LIZLLL().LJLLILLLL().isImageEditMode() || !CreateEnableImageDynamic.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public FlashMobReadHelper(FlashMobStickerEditScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = GamoraAlsExtKt.LIZIZ(scene, InterfaceC742370SxU.class);
        this.LIZJ = C680170QfM.LIZ(scene.c, IEditPageEventsDelegate.class);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1192));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1191));
    }

    public final void LIZJ(boolean z, ImageView readTextView) {
        Intrinsics.checkNotNullParameter(readTextView, "readTextView");
        this.LJFF = z;
        if (z) {
            readTextView.setImageResource(R.drawable.__res_0x7f081c98);
        } else {
            readTextView.setImageResource(R.drawable.__res_0x7f081c95);
        }
    }
}
