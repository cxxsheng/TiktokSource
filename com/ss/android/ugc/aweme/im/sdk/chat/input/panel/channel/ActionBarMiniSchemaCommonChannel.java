package com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel;

import X.AbstractC1718440ui7;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS31S1400000_42;
import kotlin.jvm.internal.ALambdaS69S1300000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ActionBarMiniSchemaCommonChannel extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIL = 0;
    public List<? extends Map<String, String>> LJIIJ;
    public final Lazy LJIIJJI;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 38;
    }

    public final int hashCode() {
        List<? extends Map<String, String>> list = this.LJIIJ;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public final String LJIILL() {
        boolean z;
        List<? extends Map<String, String>> list;
        List<? extends Map<String, String>> list2;
        Map map;
        List<? extends Map<String, String>> list3 = this.LJIIJ;
        if (list3 != null && !list3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (list = this.LJIIJ) == null || list.size() < 1 || (list2 = this.LJIIJ) == null) {
            return null;
        }
        Iterator<T> it = list2.iterator();
        if (!it.hasNext() || (map = (Map) it.next()) == null) {
            return null;
        }
        return (String) map.get("scheme");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarMiniSchemaCommonChannel(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(588));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ActionBarMiniSchemaCommonChannel) {
            return Intrinsics.areEqual(((ActionBarMiniSchemaCommonChannel) obj).LJIIJ, this.LJIIJ);
        }
        return false;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        String appId;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIILL = LJIILL();
        if (strLJIILL == null || strLJIILL.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual(Uri.parse(strLJIILL).getQueryParameter("ignoreEncrypt"), ProfileManager.VERSION)) {
            PlatformAbility.LIZIZ.getMiniApp().LIZJ(context, strLJIILL, this.LIZ.LIZ);
            return true;
        }
        SchemaInfo schemaInfoBuild = new SchemaInfo.Builder(strLJIILL).build();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openChannel the schema is ");
        sb.append(strLJIILL);
        sb.append(", maxLoadingTime: ");
        sb.append(((Number) this.LJIIJJI.getValue()).longValue());
        sb.append(" ms");
        IMLog.i(StringBuilderCache.release(sb));
        PopupToast popupToast = new PopupToast(context, new DmtLoadingLayout(context));
        popupToast.showToast();
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        String conversationId = this.LIZ.LIZ.getConversationId();
        if (schemaInfoBuild != null) {
            appId = schemaInfoBuild.getAppId();
        } else {
            appId = null;
        }
        chatRoomApi.getEncryptedGroupId(conversationId, appId, ImApiDyeHelper.LIZ(false)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).timeout(((Number) this.LJIIJJI.getValue()).longValue(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS31S1400000_42(schemaInfoBuild, strLJIILL, this, context, popupToast, 3), 56), new AConsumerS129S0100000_42((Function1) new ALambdaS69S1300000_42(this, context, strLJIILL, popupToast, 0), 56));
        return true;
    }
}
