package kotlin.jvm.internal;

import X.C1430760nE7;
import X.C1649330sue;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel.GiftEffectConfigurationViewModelForAnchor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS109S0110000_43 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS109S0110000_43 aLambdaS109S0110000_43, Object obj) {
        if (((AnnouncementApi.SubscribeRequestResponse) ((C1430760nE7) obj).data).getResponseStatus() == 1) {
            ((AnnouncementHighlightAudienceWidget) aLambdaS109S0110000_43.l0).Jh(aLambdaS109S0110000_43.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS109S0110000_43 aLambdaS109S0110000_43, Object obj) {
        C1649330sue.LJJIIJZLJL(!aLambdaS109S0110000_43.z1);
        ((GiftEffectConfigurationViewModelForAnchor) aLambdaS109S0110000_43.l0).d.setValue(Boolean.valueOf(!aLambdaS109S0110000_43.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS109S0110000_43 aLambdaS109S0110000_43, Object obj) {
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        GroupComponentDataStore groupComponentDataStore = (GroupComponentDataStore) aLambdaS109S0110000_43.l0;
        mutateExternal.LIZ((InterfaceC21118217dp) groupComponentDataStore.r.getValue(groupComponentDataStore, GroupComponentDataStore.C[9]), Boolean.valueOf(!aLambdaS109S0110000_43.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS109S0110000_43 aLambdaS109S0110000_43, Object obj) {
        GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor = (GiftEffectConfigurationViewModelForAnchor) aLambdaS109S0110000_43.l0;
        if (!giftEffectConfigurationViewModelForAnchor.e) {
            giftEffectConfigurationViewModelForAnchor.e = true;
        }
        C1649330sue.LJJIIJZLJL(aLambdaS109S0110000_43.z1);
        ((GiftEffectConfigurationViewModelForAnchor) aLambdaS109S0110000_43.l0).d.setValue(Boolean.valueOf(aLambdaS109S0110000_43.z1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0110000_43(GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftEffectConfigurationViewModelForAnchor;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0110000_43(AnnouncementHighlightAudienceWidget announcementHighlightAudienceWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = announcementHighlightAudienceWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0110000_43(GroupComponentDataStore groupComponentDataStore, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = groupComponentDataStore;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0110000_43(boolean z, GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = giftEffectConfigurationViewModelForAnchor;
    }
}
