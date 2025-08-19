package com.ss.android.ugc.aweme.im.format.cell.content.root.formatphoto;

import X.C1711350uWg;
import X.C2250831CwY;
import X.C2250841CwZ;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FormatPhotoCellUI extends StoryPictureCellUI {
    public static final C2250841CwZ Companion = new Object() { // from class: X.1CwZ
    };
    public final Lazy formatPlayServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 730));

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Context context;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View itemView = getItemView();
        if (itemView != null) {
            context = itemView.getContext();
        } else {
            context = null;
        }
        C2250831CwY.LIZIZ(context, "othershow");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI
    public void clickContent(View v) {
        BaseContent baseContent;
        String aiExt;
        Intrinsics.checkNotNullParameter(v, "v");
        Message message = getMessage();
        if (message != null && (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, StoryPictureContent.class, true)) != null && (aiExt = baseContent.getAiExt()) != null) {
            try {
                String strOptString = new JSONObject(aiExt).optString("click_url");
                if (strOptString != null && strOptString.length() != 0) {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (openSearchLandingPage(strOptString, context)) {
                        return;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ce.con4.roo.formatphoto.FormatPhotoCellUI", "clickContent", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle error: ");
                sb.append(e.getMessage());
                Log.e("FormatPhotoViewHolder", StringBuilderCache.release(sb));
            }
        }
        super.clickContent(v);
    }

    private final boolean openSearchLandingPage(String str, Context context) {
        FormatPlayServiceLogic formatPlayServiceLogic;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        String value;
        ISearchAdService iSearchAdServiceLIZJ;
        if (StringExtKt.isNotNullOrEmpty(str) && (formatPlayServiceLogic = getFormatPlayServiceLogic()) != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtBl1 = c1711350uWg.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(new JSONObject(value).optString("chat_extra", ""));
                if (!Intrinsics.areEqual(jSONObject.optString("use_exist_answer", ""), "brand_ad")) {
                    return false;
                }
                C2250831CwY.LIZIZ(context, "otherclick");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdService.class, false);
                if (serviceFromMap != null) {
                    iSearchAdServiceLIZJ = (ISearchAdService) serviceFromMap;
                } else {
                    iSearchAdServiceLIZJ = ISearchAdServiceImpl.LIZJ();
                }
                String strOptString = jSONObject.optString("extra_img_click_url");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return iSearchAdServiceLIZJ.LIZ(context, strOptString, str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ce.con4.roo.formatphoto.FormatPhotoCellUI", "openSearchLandingPage", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle error: ");
                sb.append(e.getMessage());
                Log.e("updateAwemeList", StringBuilderCache.release(sb));
            }
        }
        return false;
    }
}
