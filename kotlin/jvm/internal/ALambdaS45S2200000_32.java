package kotlin.jvm.internal;

import X.AnonymousClass0701;
import X.C1603590ris;
import X.C1636310sZe;
import X.C1636340sZh;
import X.C1636350sZi;
import X.C21198317qk;
import X.C21248617yr;
import X.InterfaceC1636380sZl;
import X.InterfaceC21236817wx;
import android.graphics.drawable.Animatable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.debug.DebugGiftPreviewDebugWidget;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS45S2200000_32 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S2200000_32 aLambdaS45S2200000_32) {
        ((LikeEggPSTopView) aLambdaS45S2200000_32.l3).getClass();
        C1603590ris.LIZ("start applying template to photo");
        AnonymousClass0701.LJIIJ().LIZIZ(aLambdaS45S2200000_32.s1, aLambdaS45S2200000_32.s0, (Map) ((Ref.ObjectRef) aLambdaS45S2200000_32.l2).element, new ALambdaS916S0100000_32((LikeEggPSTopView) aLambdaS45S2200000_32.l3, 879), new ALambdaS863S0100000_32((LikeEggPSTopView) aLambdaS45S2200000_32.l3, 333));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S2200000_32 aLambdaS45S2200000_32) {
        ALogger.d("LikeEggManager", "start applying template to photo");
        AnonymousClass0701.LJIIJ().LIZIZ(aLambdaS45S2200000_32.s1, aLambdaS45S2200000_32.s0, (Map) ((Ref.ObjectRef) aLambdaS45S2200000_32.l2).element, new ALambdaS916S0100000_32((LikeEggManager) aLambdaS45S2200000_32.l3, 887), new ALambdaS863S0100000_32((LikeEggManager) aLambdaS45S2200000_32.l3, 341));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S2200000_32 aLambdaS45S2200000_32) {
        long jLongValue;
        final DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget = (DebugGiftPreviewDebugWidget) aLambdaS45S2200000_32.l3;
        String str = aLambdaS45S2200000_32.s0;
        Long l = (Long) aLambdaS45S2200000_32.l2;
        final String str2 = aLambdaS45S2200000_32.s1;
        if (str2 != null) {
            debugGiftPreviewDebugWidget.getClass();
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str2));
            ImageLoader.LJII(debugGiftPreviewDebugWidget.g, iImageModel, -1, -1, new ImageLoadListener() { // from class: X.0ZLz
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFailed(IImageModel iImageModel2, Exception exc) {
                    ImageLoadListener.CC.$default$onFailed(this, iImageModel2, exc);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str3, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str3, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams;
                    int width;
                    if (i != 0 && i2 != 0) {
                        HSImageView hSImageView = debugGiftPreviewDebugWidget.g;
                        if (hSImageView != null) {
                            layoutParams = hSImageView.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        HSImageView hSImageView2 = debugGiftPreviewDebugWidget.g;
                        if (hSImageView2 != null) {
                            width = hSImageView2.getWidth();
                        } else {
                            width = 0;
                        }
                        if (layoutParams != null) {
                            layoutParams.height = (int) ((width / i) * i2);
                            layoutParams.width = width;
                        }
                        HSImageView hSImageView3 = debugGiftPreviewDebugWidget.g;
                        if (hSImageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                        }
                    }
                }
            });
        }
        C1636350sZi c1636350sZi = debugGiftPreviewDebugWidget.j;
        if (c1636350sZi != null) {
            c1636350sZi.LIZLLL = new InterfaceC1636380sZl() { // from class: X.0sZg
                @Override // X.InterfaceC1636380sZl
                public final void LIZ() {
                }

                @Override // X.InterfaceC1636380sZl
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1636380sZl
                public final void onStop() {
                    LinearLayout linearLayout = debugGiftPreviewDebugWidget.h;
                    if (linearLayout != null) {
                        UtilityKotlinExtentionsKt.LJIL(linearLayout);
                    }
                }

                @Override // X.InterfaceC1636380sZl
                public final void onEnd() {
                    HSImageView hSImageView = debugGiftPreviewDebugWidget.g;
                    if (hSImageView != null) {
                        UtilityKotlinExtentionsKt.LJIJJ(hSImageView);
                    }
                    LinearLayout linearLayout = debugGiftPreviewDebugWidget.h;
                    if (linearLayout != null) {
                        UtilityKotlinExtentionsKt.LJIL(linearLayout);
                    }
                }

                @Override // X.InterfaceC1636380sZl
                public final void onStart() {
                    HSImageView hSImageView;
                    if (str2 != null && (hSImageView = debugGiftPreviewDebugWidget.g) != null) {
                        UtilityKotlinExtentionsKt.LJIL(hSImageView);
                    }
                    LinearLayout linearLayout = debugGiftPreviewDebugWidget.h;
                    if (linearLayout != null) {
                        UtilityKotlinExtentionsKt.LJIJJ(linearLayout);
                    }
                }
            };
        }
        if (str != null) {
            C1636310sZe.LIZ().bX(str, new C1636340sZh(debugGiftPreviewDebugWidget));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Use effect id ");
            sb.append(l);
            C21198317qk.LIZIZ(StringBuilderCache.release(sb), 0);
            InterfaceC21236817wx interfaceC21236817wxLIZ = C1636310sZe.LIZ();
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C1636310sZe.LIZ().Hc0(interfaceC21236817wxLIZ.Wa(jLongValue), new C1636340sZh(debugGiftPreviewDebugWidget), 10);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S2200000_32(String str, String str2, String str3, Ref.ObjectRef<Map<String, String>> objectRef, LikeEggManager likeEggManager) {
        super(0);
        this.$t = likeEggManager;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = str3;
        this.l3 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S2200000_32(DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget, String str, Long l, String str2, int i) {
        super(0);
        this.$t = i;
        this.l3 = debugGiftPreviewDebugWidget;
        this.s0 = str;
        this.l2 = l;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S2200000_32(LikeEggPSTopView likeEggPSTopView, LikeEggPSTopView likeEggPSTopView2, String str, String str2, Ref.ObjectRef<Map<String, String>> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l3 = likeEggPSTopView;
        this.s1 = likeEggPSTopView2;
        this.s0 = str;
        this.l2 = str2;
    }
}
