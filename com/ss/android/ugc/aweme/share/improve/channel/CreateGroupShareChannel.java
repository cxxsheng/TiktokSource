package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CreateGroupShareChannel extends PureLogicChannel {
    public final SharePackage a;
    public final ArrayList<String> b;
    public final String c;

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f085990;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "create_group_share";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "create_group_share";
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        IImShareCallback iImShareCallback;
        MiniLunaSharePackage miniLunaSharePackage;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        map.put("enter_method", "direct_share");
        String str = "";
        if (StringExtKt.isNotNullOrEmpty(this.c)) {
            String str2 = this.c;
            if (str2 == null) {
                str2 = "";
            }
            map.put("show_reason", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_chat_click", map, "com.ss.android.ugc.aweme.share.improve.channel.CreateGroupShareChannel", "com.ss.android.ugc.aweme.share.improve.channel.CreateGroupShareChannel", "logClickGroupCreate", "()V", "0");
        SharePackage sharePackage = this.a;
        Activity activity = null;
        if ((sharePackage instanceof MiniLunaSharePackage) && (miniLunaSharePackage = (MiniLunaSharePackage) sharePackage) != null) {
            iImShareCallback = miniLunaSharePackage.c;
        } else {
            iImShareCallback = null;
        }
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ instanceof FragmentActivity) {
            activity = activityLIZ;
        }
        if (activity != null) {
            this.a.getExtras().putString("enter_method", "click_share_button_group");
            this.a.getExtras().putString("platform", "chat_group");
            IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
            SharePackage sharePackage2 = this.a;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "share_panel");
            pairArr[1] = TuplesKt.to("enter_method", "direct_share");
            String str3 = this.c;
            if (str3 != null) {
                str = str3;
            }
            pairArr[2] = TuplesKt.to("show_reason", str);
            pairArr[3] = TuplesKt.to("tech_scene_for_ab", "30");
            contactSelectPanelService.openCreateGroupAndSharePanel(activity, sharePackage2, MapsKt__MapsKt.mapOf(pairArr), "0", "8", this.b, iImShareCallback);
        }
        return true;
    }

    public CreateGroupShareChannel(SharePackage sharePackage, ArrayList<String> arrayList, String str) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = sharePackage;
        this.b = arrayList;
        this.c = str;
    }
}
