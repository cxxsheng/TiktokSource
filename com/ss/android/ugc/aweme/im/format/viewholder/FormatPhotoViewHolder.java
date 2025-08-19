package com.ss.android.ugc.aweme.im.format.viewholder;

import X.C1711350uWg;
import X.C2250831CwY;
import X.C575300Mab;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdServiceImpl;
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
public final class FormatPhotoViewHolder extends C575300Mab {
    public final Lazy n5;

    @Override // X.C575300Mab, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        Context context;
        super.s3();
        View view = this.itemView;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        C2250831CwY.LIZIZ(context, "othershow");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatPhotoViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.n5 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 778));
    }

    @Override // X.C575300Mab
    public final void p4(View v) {
        String aiExt;
        Intrinsics.checkNotNullParameter(v, "v");
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(Z2(), StoryPictureContent.class, true);
        if (baseContent != null && (aiExt = baseContent.getAiExt()) != null) {
            try {
                String strOptString = new JSONObject(aiExt).optString("click_url");
                if (strOptString != null && strOptString.length() != 0) {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (I4(strOptString, context)) {
                        return;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatPhotoViewHolder", "clickContent", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle error: ");
                sb.append(e.getMessage());
                Log.e("FormatPhotoViewHolder", StringBuilderCache.release(sb));
            }
        }
        super.p4(v);
    }

    public final boolean I4(String str, Context context) {
        FormatPlayServiceLogic formatPlayServiceLogic;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<String> interfaceC1162204ZtBl1;
        String value;
        ISearchAdService iSearchAdServiceLIZJ;
        if (StringExtKt.isNotNullOrEmpty(str) && (formatPlayServiceLogic = (FormatPlayServiceLogic) this.n5.getValue()) != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtBl1 = c1711350uWg.bl1()) != null && (value = interfaceC1162204ZtBl1.getValue()) != null) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.FormatPhotoViewHolder", "openSearchLandingPage", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle error: ");
                sb.append(e.getMessage());
                Log.e("updateAwemeList", StringBuilderCache.release(sb));
            }
        }
        return false;
    }
}
