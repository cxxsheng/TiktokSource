package kotlin.jvm.internal;

import X.InterfaceC1379840ltz;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ALambdaS44S0310000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0310000_29 aLambdaS44S0310000_29) {
        if (!aLambdaS44S0310000_29.z3) {
            ((StickerPanelLogicComponent) aLambdaS44S0310000_29.l2).B0((InfoStickerItem) aLambdaS44S0310000_29.l1);
        }
        ((InterfaceC1379840ltz) aLambdaS44S0310000_29.l0).onSuccess();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0310000_29 aLambdaS44S0310000_29) {
        String url;
        String url2;
        String string;
        String string2;
        String url3;
        String string3;
        if (aLambdaS44S0310000_29.z3) {
            StickerPanelLogicComponent stickerPanelLogicComponent = (StickerPanelLogicComponent) aLambdaS44S0310000_29.l2;
            CustomSticker customSticker = (CustomSticker) aLambdaS44S0310000_29.l1;
            stickerPanelLogicComponent.getClass();
            InfoStickerItem infoStickerItem = new InfoStickerItem();
            infoStickerItem.setEffectId(customSticker.getId());
            CustomStickerImageModel sticker = customSticker.getSticker();
            if (sticker == null || (url = sticker.getUrl()) == null) {
                url = "";
            }
            infoStickerItem.setIconUrl(url);
            infoStickerItem.setIMSticker(true);
            InfoStickerEffect infoStickerEffect = new InfoStickerEffect();
            String id = customSticker.getId();
            String title = customSticker.getTitle();
            CustomStickerImageModel thumbnail = customSticker.getThumbnail();
            String string4 = null;
            if (thumbnail != null) {
                url2 = thumbnail.getUrl();
            } else {
                url2 = null;
            }
            CustomStickerImageModel thumbnail2 = customSticker.getThumbnail();
            if (thumbnail2 != null) {
                string = Integer.valueOf(thumbnail2.getWidth()).toString();
            } else {
                string = null;
            }
            CustomStickerImageModel thumbnail3 = customSticker.getThumbnail();
            if (thumbnail3 != null) {
                string2 = Integer.valueOf(thumbnail3.getHeight()).toString();
            } else {
                string2 = null;
            }
            ProviderEffect.StickerBean stickerBean = new ProviderEffect.StickerBean(url2, string, string2, null);
            CustomStickerImageModel sticker2 = customSticker.getSticker();
            if (sticker2 != null) {
                url3 = sticker2.getUrl();
            } else {
                url3 = null;
            }
            CustomStickerImageModel sticker3 = customSticker.getSticker();
            if (sticker3 != null) {
                string3 = Integer.valueOf(sticker3.getWidth()).toString();
            } else {
                string3 = null;
            }
            CustomStickerImageModel sticker4 = customSticker.getSticker();
            if (sticker4 != null) {
                string4 = Integer.valueOf(sticker4.getHeight()).toString();
            }
            infoStickerEffect.setSticker(new ProviderEffect(id, title, null, stickerBean, new ProviderEffect.StickerBean(url3, string3, string4, null), null, null, null, null));
            infoStickerItem.setInfoStickerEffect(infoStickerEffect);
            stickerPanelLogicComponent.B0(infoStickerItem);
        }
        ((InterfaceC1379840ltz) aLambdaS44S0310000_29.l0).onSuccess();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0310000_29(boolean z, StickerPanelLogicComponent stickerPanelLogicComponent, CustomSticker customSticker, InterfaceC1379840ltz interfaceC1379840ltz, int i) {
        super(0);
        this.$t = i;
        this.z3 = z;
        this.l2 = stickerPanelLogicComponent;
        this.l1 = customSticker;
        this.l0 = interfaceC1379840ltz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0310000_29(boolean z, StickerPanelLogicComponent stickerPanelLogicComponent, InfoStickerItem infoStickerItem, InterfaceC1379840ltz interfaceC1379840ltz, int i) {
        super(0);
        this.$t = i;
        this.z3 = z;
        this.l2 = stickerPanelLogicComponent;
        this.l1 = infoStickerItem;
        this.l0 = interfaceC1379840ltz;
    }
}
