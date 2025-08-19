package com.ss.android.ugc.aweme.jingxuan.album;

import X.C0QLH;
import X.C673090QLo;
import X.C679090Qdc;
import X.InterfaceC672920QKx;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class JxMvChoosePhotoScene extends MvChoosePhotoScene {
    public final Lazy a;
    public final JxMvChoosePhotoScene$videoImageMixedControllerCreator$1 b;

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final int getAlbumFragmentContainerId() {
        return R.id.ji3;
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final int getLayoutResourceId() {
        return R.layout.__res_0x7f0d2e52;
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final C0QLH getVideoImageMixedControllerCreator() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene
    public final C673090QLo getFragmentCreator() {
        return (C673090QLo) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.jingxuan.album.JxMvChoosePhotoScene$videoImageMixedControllerCreator$1] */
    public JxMvChoosePhotoScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 320));
        this.b = new C0QLH() { // from class: com.ss.android.ugc.aweme.jingxuan.album.JxMvChoosePhotoScene$videoImageMixedControllerCreator$1
            @Override // X.C0QLH
            public final Function0<View> LIZ() {
                return new ALambdaS847S0100000_16(this.LIZ, 321);
            }

            @Override // X.C0QLH
            public final InterfaceC672920QKx LIZIZ() {
                return new VideoImageMixedControllerV2(this.LIZ.isForceLandingImageMode(), this.LIZ.getContentContainer(), this.LIZ.getMultiSelectCheckBox(), this.LIZ.getMultiSelectContainer(), this.LIZ.getSelectMediaVideoFileInfo()) { // from class: X.0QM4
                    public final View LJJIZ;
                    public final FrameLayout LJJJ;

                    @Override // com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2
                    public final int LJJII() {
                        return ViewCompat.MEASURED_STATE_MASK;
                    }

                    @Override // com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2
                    public final int LJJIII(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060367);
                    }

                    @Override // com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2
                    public final int LJJIIJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
                    }

                    @Override // com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedControllerV2
                    public final CharSequence LJJIFFI(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        MediaModel mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIIIIZZ);
                        if (mediaModel != null && mediaModel.isVideoType() && this.LJIIIIZZ.size() == 1) {
                            String string = context.getString(R.string.__res_0x7f112258);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }
                        return super.LJJIFFI(context);
                    }

                    {
                        Intrinsics.checkNotNullParameter(selectMediaVideoFileInfo, "selectMediaVideoFileInfo");
                        this.LJJIZ = view;
                        this.LJJJ = frameLayout;
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.album.MvChoosePhotoScene, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = findViewById(R.id.content_container);
        if (viewFindViewById != null) {
            C679090Qdc.LIZJ(viewFindViewById, null, null, null, Integer.valueOf(UtilityKotlinExtentionsKt.getDpInt(62)));
        }
    }
}
