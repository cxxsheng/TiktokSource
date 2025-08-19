package com.bytedance.user.engagement.sys.suggestion.service.impl;

import X.AbstractC404640Fn1;
import X.C0I00;
import X.C0I03;
import X.C0I0F;
import X.C463080Hz5;
import X.C463480Hzj;
import X.C463640Hzz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class SysSuggestionChannelManagerServiceImpl {
    public static final SysSuggestionChannelManagerServiceImpl LIZ = new SysSuggestionChannelManagerServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS306S0000000_10.get$arr$(118));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(117));

    public final void LIZLLL() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SysSuggestionChannelManagerServiceImpl$init$1(null), 2, null);
    }

    public static Set LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getAvailableSuggestionAdapter]availableSuggestionAdapter :");
        Lazy lazy = LIZJ;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default((Set) lazy.getValue(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb.append(' ');
        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", StringBuilderCache.release(sb));
        return (Set) lazy.getValue();
    }

    public final void LJFF(AbstractC404640Fn1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = LIZIZ().iterator();
        while (it.hasNext()) {
            ((C0I03) it.next()).sendEventToSDK(event);
        }
    }

    public final boolean LJ(SysSuggestionService.SuggestionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        for (C0I03 c0i03 : LIZIZ()) {
            if (c0i03.isAvailable() && c0i03.getSuggestionType() == type) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(type);
                sb.append("isAvailable");
                C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    public final List<C463480Hzj> LIZJ(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (C0I03 c0i03 : LIZIZ()) {
            try {
                arrayList.add(c0i03.getDeviceToken(z));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.SysSuggestionChannelManagerServiceImpl", "getDeviceToken", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getDeviceToken]error when getDeviceToken for ");
                sb.append(c0i03.getSuggestionType());
                sb.append(' ');
                C463080Hz5.LIZIZ("SysSuggestionChannelManagerServiceImpl", StringBuilderCache.release(sb));
                arrayList.add(new C463480Hzj(c0i03.getSuggestionType(), false, null, th.getLocalizedMessage(), 4));
            }
        }
        return arrayList;
    }

    public final void LIZ(JSONArray data) throws JSONException {
        SysSuggestionService.SuggestionType suggestionType;
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        int length = data.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(data, i);
                C0I0F c0i0f = SysSuggestionService.SuggestionType.Companion;
                int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "suggestion_type");
                c0i0f.getClass();
                SysSuggestionService.SuggestionType[] suggestionTypeArrValues = SysSuggestionService.SuggestionType.values();
                int length2 = suggestionTypeArrValues.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length2) {
                        suggestionType = suggestionTypeArrValues[i4];
                        i4++;
                        if (suggestionType.getValue() == i3) {
                            break;
                        }
                    } else {
                        suggestionType = SysSuggestionService.SuggestionType.Unknown;
                        break;
                    }
                }
                Iterator it = LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C0I03) next).getSuggestionType() == suggestionType) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0I03 c0i03 = (C0I03) next;
                if (c0i03 != null) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "data");
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "suggestionData.getJSONAr…stants.RESPONSE_KEY_DATA)");
                    c0i03.donation(jSONArray, null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.SysSuggestionChannelManagerServiceImpl", "donation", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("SysSuggestionChannelManagerServiceImpl", "[donation]error when donation ", th);
                C463640Hzz.a.LJJ(new C0I00(false, SysSuggestionService.SuggestionType.Unknown, null, null, null, 103, Intrinsics.stringPlus("error when ChannelManager donation:", th.getLocalizedMessage()), null, 156));
            }
            i = i2;
        }
    }
}
