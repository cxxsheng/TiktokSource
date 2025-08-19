package com.ss.android.ugc.aweme.album;

import X.C0GW1;
import X.C0QLQ;
import X.C0QNH;
import X.C0R66;
import X.C2269431DlS;
import X.C2401531It2;
import X.C674400QQp;
import X.C681190Qh0;
import X.InterfaceC672930QKy;
import X.InterfaceC681120Qgt;
import X.InterfaceC681130Qgu;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory;
import com.ss.android.ugc.aweme.property.ToolsPresetAlbumSmartVideoConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.template.ToolsTemplateServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumComponentFactoryImpl implements IAlbumComponentFactory {
    public static volatile AlbumComponentFactoryImpl LIZ;

    public static AlbumComponentFactoryImpl LJ() {
        if (LIZ == null) {
            synchronized (AlbumComponentFactoryImpl.class) {
                if (LIZ == null) {
                    LIZ = new AlbumComponentFactoryImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final InterfaceC672930QKy LIZLLL(Activity activity) {
        return new CutSameController(activity);
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final boolean LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        if (ToolsTemplateServiceImpl.LIZ().hideChooseTemplateScene(diContainer)) {
            return true;
        }
        return false;
    }

    public static C0QLQ LJFF(FragmentActivity fragmentActivity, ObjectContainer objectContainer, PixelPlasticEnterFrom pixelPlasticEnterFrom) {
        ShortVideoContext shortVideoContext;
        String mvSource;
        Creation creation;
        DataConfig dataConfig;
        OneClickFilmConfig oneClickFilmConfig;
        Object obj = null;
        if (objectContainer != null) {
            shortVideoContext = (ShortVideoContext) objectContainer.LJIILIIL(null, ShortVideoContext.class);
        } else {
            shortVideoContext = null;
        }
        C2401531It2 c2401531It2 = PixelPlasticEnterFrom.Companion;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (dataConfig = creation.getDataConfig()) != null && (oneClickFilmConfig = dataConfig.getOneClickFilmConfig()) != null) {
            mvSource = oneClickFilmConfig.getMvSource();
        } else {
            mvSource = null;
        }
        c2401531It2.getClass();
        Iterator it = C2401531It2.LIZ().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((PixelPlasticEnterFrom) next).getName(), mvSource)) {
                obj = next;
                break;
            }
        }
        PixelPlasticEnterFrom pixelPlasticEnterFrom2 = (PixelPlasticEnterFrom) obj;
        if (((Boolean) ToolsPresetAlbumSmartVideoConfig.LIZ.getValue()).booleanValue() && shortVideoContext != null) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "default");
            LifecycleOwner lifecycleOwnerLJ = C0R66.LJ(objectContainer, fragmentActivity, true);
            if (pixelPlasticEnterFrom2 != null) {
                pixelPlasticEnterFrom = pixelPlasticEnterFrom2;
            }
            return new AlbumAutoFilmChosenResultImpl(fragmentActivity, lifecycleOwnerLJ, shortVideoContext, pixelPlasticEnterFrom);
        }
        return new C681190Qh0(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    public final void LIZIZ(int i, AlsComponentBuilder builder, MvChoosePhotoScene parentScene) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C674400QQp.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC681120Qgt.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, InterfaceC681120Qgt.class, C674400QQp.class, new ALambdaS489S0200000_16(new C0GW1(), builder, 11));
        if (C0QNH.LIZIZ(i)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(AlbumPreMusicComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC681130Qgu.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            builder.LIZ.LIZ(null, attachOption, null, InterfaceC681130Qgu.class, AlbumPreMusicComponent.class, new ALambdaS485S0200000_12(new C0GW1(), builder, 24));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d5  */
    @Override // com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0QLQ LIZJ(final androidx.fragment.app.FragmentActivity r15, final com.bytedance.objectcontainer.ObjectContainer r16, final int r17, int r18, long r19, long r21, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r23, com.bytedance.objectcontainer.ObjectContainer r24, com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r25) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.AlbumComponentFactoryImpl.LIZJ(androidx.fragment.app.FragmentActivity, com.bytedance.objectcontainer.ObjectContainer, int, int, long, long, kotlin.jvm.functions.Function1, com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel):X.0QLQ");
    }
}
