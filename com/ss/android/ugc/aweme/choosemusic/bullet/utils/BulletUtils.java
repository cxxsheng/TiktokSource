package com.ss.android.ugc.aweme.choosemusic.bullet.utils;

import X.C1019600cWx;
import X.C1333330kgy;
import X.C1333370kh2;
import X.C1333380kh3;
import X.C1333410kh6;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class BulletUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(final Context context, final String schema, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (TextUtils.isEmpty(schema)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Function1<Uri, C1333330kgy> function1 = new Function1<Uri, C1333330kgy>() { // from class: com.ss.android.ugc.aweme.choosemusic.bullet.utils.BulletUtils$preloadBulletView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1333330kgy invoke(Uri uri) throws JSONException {
                Bundle bundleLIZ;
                Uri it = uri;
                Intrinsics.checkNotNullParameter(it, "it");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().canLynxPreloadLayoutAsync()) {
                    bundleLIZ = BulletUtils.LIZ(context, null, null);
                } else {
                    bundleLIZ = null;
                }
                BulletContainerView bulletContainerViewLIZ = C1019600cWx.LIZ(context);
                String str2 = schema;
                String str3 = str;
                Uri uriOldToNew = BulletUriBuilder.oldToNew(str2);
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                if (str3 != null) {
                    ?? FromString = LynxInitDataWrapper.Companion.fromString(str3);
                    FromString.put("isPreload", Boolean.TRUE);
                    objectRef.element = FromString;
                    contextProviderFactory.registerHolder(LynxInitDataWrapper.class, FromString);
                }
                bulletContainerViewLIZ.loadUri(uriOldToNew, bundleLIZ, contextProviderFactory, null);
                ContextProviderFactory contextProviderFactory2 = new ContextProviderFactory();
                contextProviderFactory2.registerHolder(String.class, str);
                contextProviderFactory2.registerHolder(LynxInitDataWrapper.class, objectRef.element);
                C1333330kgy c1333330kgy = new C1333330kgy(bulletContainerViewLIZ, contextProviderFactory2);
                String str4 = schema;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("preload_cost", System.currentTimeMillis() - jCurrentTimeMillis);
                BulletUtils.LIZIZ("preload", str4, null, jSONObject);
                return c1333330kgy;
            }
        };
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C1333410kh6 c1333410kh6 = C1333370kh2.LIZ;
        c1333410kh6.getClass();
        C1333330kgy c1333330kgy = (C1333330kgy) function1.invoke(uri);
        ((ArrayList) c1333410kh6.LIZ).add(new C1333380kh3(uri, c1333330kgy));
    }

    public static Bundle LIZ(Context context, Integer num, Integer num2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        if (num != null && num.intValue() > 0) {
            iMakeMeasureSpec = num.intValue();
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824);
        }
        bundle.putInt("lynx_preset_width_spec", iMakeMeasureSpec);
        if (num2 != null && num2.intValue() > 0) {
            iMakeMeasureSpec2 = num2.intValue();
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        bundle.putInt("lynx_preset_height_spec", iMakeMeasureSpec2);
        bundle.putBoolean("preset_safe_point", true);
        bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
        return bundle;
    }

    public static void LIZIZ(String type, String schema, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", type);
        jSONObject3.put("schema", schema);
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject.opt(next));
            }
        }
        MonitorUtils.monitorEvent("search_bullet_preload_report", jSONObject3, jSONObject2, null);
    }
}
