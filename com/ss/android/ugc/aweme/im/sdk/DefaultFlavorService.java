package com.ss.android.ugc.aweme.im.sdk;

import X.C112J;
import X.C1740710vI2;
import X.C1750550vXu;
import X.InterfaceC1719220ujN;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.AuthType;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.DuoshanV2VersionSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMUnsupportedEntrySetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class DefaultFlavorService implements IIMFlavorService {
    public static volatile DefaultFlavorService LIZ;

    public static DefaultFlavorService LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIFFI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIIJZLJL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIIZI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIJIIJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIJL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIJLIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJIL(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJJJL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final int LJJJJL(int i) {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJJZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJJZI() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJLZIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJLIIIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void isImReduction() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final AuthType getAuthType() {
        return AuthType.UNKNOWN_AUTH;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJI() {
        return IMUnsupportedEntrySetting.LIZ("close_friends");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final ArrayList<String> LJIILIIL() {
        return new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJ() {
        return IMUnsupportedEntrySetting.LIZ("work_bench");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJII() {
        return IMUnsupportedEntrySetting.LIZ("red_packet");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJIII() {
        return IMUnsupportedEntrySetting.LIZ("share_window");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJJJJ() {
        return IMUnsupportedEntrySetting.LIZ("search_mix_entrance");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJJJLL() {
        return IMUnsupportedEntrySetting.LIZ("medical");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJLI() {
        return IMUnsupportedEntrySetting.LIZ("customer_service");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIJJ() {
        PlatformAbility.LIZIZ.getDonation().LIZJ();
    }

    public static IIMFlavorService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IIMFlavorService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final String LJIJI() throws Resources.NotFoundException {
        String string = C1740710vI2.LJFF().getString(R.string.__res_0x7f114562);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJLIIIJ() {
        if (PlatformAbility.LIZIZ.getApplication().getAppVersionCode() >= ((Number) DuoshanV2VersionSetting.LIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIIJ(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final long LJJIJIIJIL(String str) {
        Long longOrNull;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJIJIL(DmtDefaultStatus.Builder emptyBuilder) {
        Intrinsics.checkNotNullParameter(emptyBuilder, "emptyBuilder");
        emptyBuilder.LJFF("列表为空");
        emptyBuilder.LIZJ("列表为空");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJIIZILJ(boolean z) {
        if (z) {
            PlatformAbility.LIZIZ.getDonation().LIZLLL();
        } else {
            PlatformAbility.LIZIZ.getDonation().LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final Drawable LJJJJIZL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082aaf);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
            return drawable;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final boolean LJJJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorPrimary});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            typedArrayObtainStyledAttributes.recycle();
            IMLog.i("Session_List is Not AppCompatTheme");
        } else {
            typedArrayObtainStyledAttributes.recycle();
            IMLog.i("Session_List isAppCompatTheme");
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJL(String key, C1750550vXu value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJJJJLI(InterfaceC1719220ujN block, Class<? extends RipsServiceLogic> clazz, RipsServiceLogic.ServiceType type) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.IIMFlavorService
    public final void LJII(Map<String, String> param, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        param.put("is_myself_condition", str);
        if (!z2) {
            str2 = "0";
        }
        param.put("is_maya_installed", str2);
    }
}
