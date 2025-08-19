package com.bytedance.android.ug.expore.widget.aweme;

import X.AnonymousClass0112;
import X.C398180Fcb;
import X.C464620I3t;
import X.InterfaceC464590I3q;
import X.InterfaceC969790bEc;
import Y.AConsumerS112S0100000_25;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public abstract class UgAwemeFeedAction extends BaseDesktopWidgetAction {
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f7305m;
    public final long n;

    public abstract int LJJIZ();

    public abstract SparseArray<Integer> LJJJ();

    public abstract int LJJJI();

    public abstract int LJJJIL();

    public abstract int LJJJJ();

    public abstract SparseArray<Integer> LJJJJI();

    public abstract float LJJJJIZL();

    public abstract float LJJJJJL();

    public abstract float LJJJJL();

    public abstract String LJJJJLI();

    public abstract float LJJJJLL();

    public abstract RemoteViews LJJJJZ(Context context, int i, int i2);

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return new C398180Fcb() { // from class: X.0f4O
            {
                super(this.b);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZIZ(final Context context, Bundle bundle, int[] widgetIds) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    final UgAwemeFeedAction ugAwemeFeedAction = this.b;
                    TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
                    QmiHandler.setName2(transmitHandler, "UgAwemeFeedAction$appWidgetStatusListener$1_onEnabled");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0f4P
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C464620I3t.LIZJ(context, null, ugAwemeFeedAction.LJJIIZ());
                        }
                    }, 5000L);
                }
            }
        };
    }

    public UgAwemeFeedAction() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgAwemeFeedAction_");
        sb.append(LJJIIZ());
        this.f = StringBuilderCache.release(sb);
        this.g = "ug_aweme_feed_widget";
        this.h = "D22";
        this.i = "D24";
        this.j = "sslocal://land_tab?tabid=homepage_hot";
        this.k = "click_schema_lhft_50476474a";
        this.l = 5;
        AnonymousClass0112.LIZ.getClass();
        this.n = AnonymousClass0112.LIZIZ;
    }

    public static boolean LJJJJZI() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "huawei", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final Bitmap LJJJJJ(Context context, AwemeWidgetContent awemeWidgetContent) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), LJJJIL());
        String tag = awemeWidgetContent.getTag();
        if (tag != null) {
            if (StringsKt__StringsKt.isBlank(tag)) {
                remoteViews.setViewVisibility(R.id.bia, 8);
            } else {
                remoteViews.setViewVisibility(R.id.bia, 0);
            }
            remoteViews.setTextViewText(R.id.bia, tag);
        }
        String author = awemeWidgetContent.getAuthor();
        if (author != null) {
            remoteViews.setTextViewText(R.id.bhb, author);
        }
        String title = awemeWidgetContent.getTitle();
        if (title != null) {
            if (StringsKt__StringsKt.isBlank(title)) {
                remoteViews.setViewVisibility(R.id.bic, 8);
            } else {
                remoteViews.setViewVisibility(R.id.bic, 0);
            }
            remoteViews.setTextViewText(R.id.bic, title);
        }
        Bitmap bitmapLJJIIZI = BaseDesktopWidgetAction.LJJIIZI((int) LJJJJLL(), (int) LJJJJL(), context, remoteViews);
        if (bitmapLJJIIZI == null) {
            return null;
        }
        return BaseDesktopWidgetAction.LJJIJIL(LJJJJLL(), LJJJJL(), LJJJJIZL(), context, bitmapLJJIIZI);
    }

    public final void LJJJLIIL(int i, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("install_name", LJJIIZ().getValue());
        eventMapBuilderNewBuilder.appendParam("widget_id", i);
        eventMapBuilderNewBuilder.appendParam("result", str);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_widget_aweme_widget", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction", "com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction", "mobUgDesktopAwemeWidget", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final PendingIntent LJJIL(int i, Context context, String str) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            if (!Intrinsics.areEqual(obj, "gd_label")) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            List<String> queryParameters = uri.getQueryParameters(str2);
            Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
            Iterator<T> it2 = queryParameters.iterator();
            while (it2.hasNext()) {
                builderClearQuery.appendQueryParameter(str2, (String) it2.next());
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LJIILLIIL(i, context, LJJIIZ(), string, "", "widget", this.k, null);
    }

    public final RemoteViews LJJIJLIJ(Context context, int i, int i2, int i3) {
        RemoteViews remoteViewsLJJJJZ = LJJJJZ(context, i2, i3);
        Bitmap bitmapLJJIIZI = BaseDesktopWidgetAction.LJJIIZI((int) LJJJJLL(), (int) LJJJJL(), context, remoteViewsLJJJJZ);
        if (bitmapLJJIIZI == null) {
            return remoteViewsLJJJJZ;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), LJJJI());
        remoteViews.setImageViewBitmap(R.id._0a__res_0x7f0aab97, bitmapLJJIIZI);
        remoteViews.setImageViewBitmap(R.id.i_z, bitmapLJJIIZI);
        remoteViews.setOnClickPendingIntent(R.id.bhv, LJJIL(i, context, this.j));
        return remoteViews;
    }

    public final void LJJIJL(final Context context, final int i, final AwemeWidgetContent awemeWidgetContent, final Function2<? super RemoteViews, ? super RemoteViews, Unit> function2) {
        boolean z;
        final String materialUrl = awemeWidgetContent.getMaterialUrl();
        if (materialUrl == null) {
            materialUrl = "";
        }
        if (materialUrl.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Integer numValueOf = null;
        if (z) {
            function2.invoke(null, null);
            return;
        }
        Integer type = awemeWidgetContent.getType();
        if (type != null) {
            if (type.intValue() == 0) {
                final Bitmap bitmapLJJJJJ = LJJJJJ(context, awemeWidgetContent);
                float fLJJJJLL = LJJJJLL() * LJJJJJL();
                float fLJJJJL = LJJJJL() * LJJJJJL();
                float fLJJJJIZL = LJJJJIZL() * LJJJJJL();
                if (bitmapLJJJJJ != null) {
                    numValueOf = Integer.valueOf(bitmapLJJJJJ.getByteCount());
                }
                LJJIIJ(context, materialUrl, fLJJJJLL, fLJJJJL, fLJJJJIZL, numValueOf, new Function1<List<? extends Bitmap>, Unit>() { // from class: com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction$createAwemeItemRemoteView$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Bitmap> list) {
                        Integer numValueOf2;
                        List<? extends Bitmap> listSubList = list;
                        String str = this.this$0.f;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get gif info, bitmap size is ");
                        if (listSubList != null) {
                            numValueOf2 = Integer.valueOf(listSubList.size());
                        } else {
                            numValueOf2 = null;
                        }
                        sb.append(numValueOf2);
                        sb.append(", url is ");
                        sb.append(materialUrl);
                        ALog.i(str, StringBuilderCache.release(sb));
                        if (listSubList != null && listSubList.size() > 4) {
                            this.this$0.getClass();
                            if (UgAwemeFeedAction.LJJJJZI() && listSubList.size() > 14) {
                                listSubList = listSubList.subList(0, 14);
                            }
                            String packageName = context.getPackageName();
                            SparseArray<Integer> sparseArrayLJJJ = this.this$0.LJJJ();
                            UgAwemeFeedAction ugAwemeFeedAction = this.this$0;
                            Integer num = sparseArrayLJJJ.get(ugAwemeFeedAction.l, Integer.valueOf(ugAwemeFeedAction.LJJIZ()));
                            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                            RemoteViews remoteViews = new RemoteViews(packageName, num.intValue());
                            String schema = awemeWidgetContent.getSchema();
                            if (schema != null) {
                                remoteViews.setOnClickPendingIntent(R.id.bhv, this.this$0.LJJIL(i, context, schema));
                            }
                            if (listSubList != null) {
                                Context context2 = context;
                                for (Bitmap bitmap : listSubList) {
                                    RemoteViews remoteViews2 = new RemoteViews(context2.getPackageName(), R.layout.__res_0x7f0d43e5);
                                    remoteViews2.setImageViewBitmap(R.id.jyh, bitmap);
                                    remoteViews.addView(R.id.bhy, remoteViews2);
                                }
                                Bitmap bitmap2 = listSubList.get(listSubList.size() - 1);
                                if (bitmap2 != null) {
                                    remoteViews.setBitmap(R.id.i_z, "setImageBitmap", bitmap2);
                                }
                            }
                            Bitmap bitmap3 = bitmapLJJJJJ;
                            if (bitmap3 == null) {
                                function2.invoke(remoteViews, null);
                            } else {
                                remoteViews.setImageViewBitmap(R.id._0a__res_0x7f0aab97, bitmap3);
                            }
                            function2.invoke(remoteViews, null);
                        } else {
                            UgAwemeFeedAction ugAwemeFeedAction2 = this.this$0;
                            Context context3 = context;
                            int i2 = i;
                            String lastFrameUrl = awemeWidgetContent.getLastFrameUrl();
                            AwemeWidgetContent awemeWidgetContent2 = awemeWidgetContent;
                            Function2<RemoteViews, RemoteViews, Unit> function22 = function2;
                            ugAwemeFeedAction2.getClass();
                            AppWidgetResourceManager.LIZIZ(lastFrameUrl, new UgAwemeFeedAction$getStaticImageRemoteView$1(ugAwemeFeedAction2, function22, context3, awemeWidgetContent2, i2));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            if (type.intValue() == 1 || type.intValue() == 2) {
                AppWidgetResourceManager.LIZIZ(awemeWidgetContent.getMaterialUrl(), new UgAwemeFeedAction$getStaticImageRemoteView$1(this, function2, context, awemeWidgetContent, i));
                return;
            }
        }
        function2.invoke(null, null);
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(final Context context, AppWidgetKey key, final int i, Bundle bundle) {
        String string;
        Observable<AwemeWidgetResponse> observableObserveOn;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            string = bundle.getString(MiPushCommandMessage.KEY_REASON, "");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "recommend_status_changed")) {
            return null;
        }
        String str = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewRefreshView, start, bitmapW is cornderRadius is ");
        sb.append(LJJJJIZL());
        ALog.i(str, StringBuilderCache.release(sb));
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ALog.i(this.f, "teen mode");
            if (TiktokSkinHelper.systemNightMode()) {
                return LJJIJLIJ(context, i, R.drawable.__res_0x7f082611, R.string.__res_0x7f11b460);
            }
            return LJJIJLIJ(context, i, R.drawable.__res_0x7f082610, R.string.__res_0x7f11b460);
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ALog.i(this.f, "guest mode");
            if (TiktokSkinHelper.systemNightMode()) {
                return LJJIJLIJ(context, i, R.drawable.__res_0x7f08260e, R.string.__res_0x7f11b45f);
            }
            return LJJIJLIJ(context, i, R.drawable.__res_0x7f08260d, R.string.__res_0x7f11b45f);
        }
        boolean z = true;
        if (bundle != null && (string2 = bundle.getString(MiPushCommandMessage.KEY_REASON, "")) != null && Intrinsics.areEqual(string2, "login_or_logout")) {
            this.f7305m = System.currentTimeMillis();
        } else {
            if (System.currentTimeMillis() - this.f7305m <= this.n) {
                z = false;
            }
            String str2 = this.f;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canUpdate is ");
            sb2.append(z);
            sb2.append(", last refresh time is ");
            sb2.append(this.f7305m);
            sb2.append(", now is ");
            sb2.append(System.currentTimeMillis());
            ALog.i(str2, StringBuilderCache.release(sb2));
            if (z) {
                this.f7305m = System.currentTimeMillis();
            }
            return null;
        }
        String str3 = this.g;
        String strLJJJJLI = LJJJJLI();
        InterfaceC969790bEc interfaceC969790bEc = new InterfaceC969790bEc() { // from class: com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction$createWidgetRemoteView$1
            @Override // X.InterfaceC969790bEc
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                String str4 = this.LIZ.f;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request data onFailed, info is ");
                sb3.append(throwable.getMessage());
                ALog.i(str4, StringBuilderCache.release(sb3));
                this.LIZ.LJJJLIIL(i, "fail", String.valueOf(throwable.getMessage()));
            }

            @Override // X.InterfaceC969790bEc
            public final void LIZ(AwemeWidgetResponse awemeWidgetResponse) {
                List<AwemeWidgetContent> content;
                Integer numValueOf;
                final RemoteViews remoteViewsLJJIJLIJ;
                Intrinsics.checkNotNullParameter(awemeWidgetResponse, "awemeWidgetResponse");
                this.LIZ.LJJJLIIL(i, "success", "");
                AwemeWidgetInfo data = awemeWidgetResponse.getData();
                if (data != null && (content = data.getContent()) != null) {
                    String str4 = this.LIZ.f;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("request data onSuccess, aweme widget content data is ");
                    sb3.append(content.size());
                    ALog.i(str4, StringBuilderCache.release(sb3));
                    if (content.isEmpty()) {
                        return;
                    }
                    AwemeWidgetInfo data2 = awemeWidgetResponse.getData();
                    Integer numValueOf2 = null;
                    if (data2 != null) {
                        numValueOf = Integer.valueOf(data2.getRefreshInterval());
                    } else {
                        numValueOf = null;
                    }
                    AwemeWidgetInfo data3 = awemeWidgetResponse.getData();
                    if (data3 != null) {
                        numValueOf2 = Integer.valueOf(data3.getPollInterval());
                    }
                    String str5 = this.LIZ.f;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("refresh interval is ");
                    sb4.append(numValueOf);
                    sb4.append(", pollIntervalFromServer is ");
                    sb4.append(numValueOf2);
                    ALog.i(str5, StringBuilderCache.release(sb4));
                    if (numValueOf != null && numValueOf2 != null) {
                        this.LIZ.l = numValueOf2.intValue();
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        UgAwemeFeedAction ugAwemeFeedAction = this.LIZ;
                        Context context2 = context;
                        int i2 = i;
                        ugAwemeFeedAction.getClass();
                        if (TiktokSkinHelper.systemNightMode()) {
                            remoteViewsLJJIJLIJ = ugAwemeFeedAction.LJJIJLIJ(context2, i2, R.drawable.__res_0x7f0831f2, R.string.__res_0x7f110091);
                        } else {
                            remoteViewsLJJIJLIJ = ugAwemeFeedAction.LJJIJLIJ(context2, i2, R.drawable.__res_0x7f0801ec, R.string.__res_0x7f110091);
                        }
                        if (content.size() > 1) {
                            final UgAwemeFeedAction ugAwemeFeedAction2 = this.LIZ;
                            final Context context3 = context;
                            final int i3 = i;
                            for (final AwemeWidgetContent awemeWidgetContent : content) {
                                ugAwemeFeedAction2.LJJIJL(context3, i3, awemeWidgetContent, new Function2<RemoteViews, RemoteViews, Unit>() { // from class: com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction$createWidgetRemoteView$1$onSuccess$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(RemoteViews remoteViews, RemoteViews remoteViews2) {
                                        boolean z2;
                                        RemoteViews remoteViews3 = remoteViews;
                                        RemoteViews remoteViews4 = remoteViews2;
                                        if (remoteViews3 != null || remoteViews4 != null) {
                                            boolean z3 = true;
                                            if (!booleanRef.element) {
                                                C464620I3t.LJ(i3, remoteViewsLJJIJLIJ, null);
                                                booleanRef.element = true;
                                            }
                                            String packageName = context3.getPackageName();
                                            SparseArray<Integer> sparseArrayLJJJJI = ugAwemeFeedAction2.LJJJJI();
                                            UgAwemeFeedAction ugAwemeFeedAction3 = ugAwemeFeedAction2;
                                            Integer num = sparseArrayLJJJJI.get(ugAwemeFeedAction3.l, Integer.valueOf(ugAwemeFeedAction3.LJJJJ()));
                                            Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                                            RemoteViews remoteViews5 = new RemoteViews(packageName, num.intValue());
                                            if (remoteViews3 != null) {
                                                remoteViews5.addView(R.id._4n9_res_0x7f0ac6e4, remoteViews3);
                                                C464620I3t.LJ(i3, remoteViews5, null);
                                            } else if (remoteViews4 != null) {
                                                remoteViews5.addView(R.id._4n9_res_0x7f0ac6e4, remoteViews4);
                                                C464620I3t.LJ(i3, remoteViews5, null);
                                            }
                                            String str6 = ugAwemeFeedAction2.f;
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("create aweme item view: item is ");
                                            sb5.append(awemeWidgetContent.getAuthor());
                                            sb5.append(", awemeItemRemoteViews is ");
                                            if (remoteViews3 == null) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            sb5.append(z2);
                                            sb5.append(" staticItemRemoteViews is ");
                                            if (remoteViews4 != null) {
                                                z3 = false;
                                            }
                                            sb5.append(z3);
                                            ALog.i(str6, StringBuilderCache.release(sb5));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                            return;
                        }
                        final AwemeWidgetContent awemeWidgetContent2 = content.get(0);
                        final UgAwemeFeedAction ugAwemeFeedAction3 = this.LIZ;
                        Context context4 = context;
                        final int i4 = i;
                        ugAwemeFeedAction3.LJJIJL(context4, i4, awemeWidgetContent2, new Function2<RemoteViews, RemoteViews, Unit>() { // from class: com.bytedance.android.ug.expore.widget.aweme.UgAwemeFeedAction$createWidgetRemoteView$1$onSuccess$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(RemoteViews remoteViews, RemoteViews remoteViews2) {
                                RemoteViews remoteViews3 = remoteViews;
                                RemoteViews remoteViews4 = remoteViews2;
                                if (remoteViews3 != null || remoteViews4 != null) {
                                    if (!booleanRef.element) {
                                        C464620I3t.LJ(i4, remoteViewsLJJIJLIJ, null);
                                        booleanRef.element = false;
                                    }
                                    if (remoteViews3 != null) {
                                        C464620I3t.LJ(i4, remoteViews3, null);
                                    } else if (remoteViews4 != null) {
                                        C464620I3t.LJ(i4, remoteViews4, null);
                                    }
                                    String str6 = ugAwemeFeedAction3.f;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("create aweme item view: item is ");
                                    sb5.append(awemeWidgetContent2.getAuthor());
                                    ALog.i(str6, StringBuilderCache.release(sb5));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
        };
        Observable<AwemeWidgetResponse> observableSubscribeOn = ((API) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(API.class)).requestSceneStrategyConfig(str3, strLJJJJLI, "").subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(Schedulers.io())) != null) {
            observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS907S0100000_23(interfaceC969790bEc, 7), 10), new AConsumerS112S0100000_25((Function1) new ALambdaS907S0100000_23(interfaceC969790bEc, 8), 10));
        }
        return null;
    }
}
