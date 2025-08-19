package com.bytedance.android.shopping.slice.preload;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SlcWarmUpTemplateProvider implements ISlcTemplateProvider {
    public final Context LIZ;
    public final SlcWarmUpModel LIZIZ;
    public final HashMap<String, SlcTemplateCreateResult> LIZJ;

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
    public final void release() {
    }

    public SlcWarmUpTemplateProvider(Context context, SlcWarmUpModel warmUpModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(warmUpModel, "warmUpModel");
        this.LIZ = context;
        this.LIZIZ = warmUpModel;
        this.LIZJ = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
    public final void loadTemplate(SlcCreateViewInfo createViewInfo, Map<String, ? extends Object> map, ISlcTemplateCreateListener listener) throws Throwable {
        String prefixAsGeckoCDN;
        SlcElement slcElement;
        SlcTemplateCreateResult slcTemplateCreateResult;
        Intrinsics.checkNotNullParameter(createViewInfo, "createViewInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SlcElement template = this.LIZIZ.getTemplate(createViewInfo.getName());
        if (template == null) {
            SlcTemplateCreateResult slcTemplateCreateResult2 = this.LIZJ.get(createViewInfo.getUrl());
            if (slcTemplateCreateResult2 != null) {
                listener.notifyTemplateCreate(slcTemplateCreateResult2);
                return;
            }
            String url = createViewInfo.getUrl();
            ?? r13 = 0;
            Throwable th = null;
            try {
                String path = Uri.parse(url).getPath();
                if (path != null && (prefixAsGeckoCDN = GeckoXAdapter.Companion.getPrefixAsGeckoCDN(path)) != null) {
                    GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(url, prefixAsGeckoCDN);
                    if (channelBundleByPrefix == null) {
                        SlcLogUtil.INSTANCE.e(new ALambdaS88S1000000_37(url, 9));
                    } else {
                        try {
                            String channel = channelBundleByPrefix.getChannel();
                            String bundle = channelBundleByPrefix.getBundle();
                            if (channel.length() == 0 || bundle.length() == 0) {
                                SlcLogUtil.INSTANCE.e(new ALambdaS921S0100000_37(channelBundleByPrefix, 86));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("offline/");
                            sb.append(channel);
                            sb.append('/');
                            sb.append(bundle);
                            InputStream inputStreamOpen = this.LIZ.getAssets().open(StringBuilderCache.release(sb));
                            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
                            try {
                                Object objFromJson = GsonUtil.fromJson(TextStreamsKt.readText(inputStreamReader), (Class<Object>) SlcElement.class);
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                slcElement = (SlcElement) objFromJson;
                                try {
                                    CloseableKt.closeFinally(inputStreamReader, null);
                                    boolean z = false;
                                    int i = 509;
                                    this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(r13, slcElement, z, r13, i));
                                    slcTemplateCreateResult = new SlcTemplateCreateResult(r13, slcElement, z, r13, i);
                                } catch (Exception e) {
                                    e = e;
                                    try {
                                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.pre1.slc1", "lotem", "java/lang/Exception", ProfileManager.VERSION);
                                        SlcDebug.ensureNotReachHere(e, e.getMessage());
                                        boolean z2 = false;
                                        int i2 = 509;
                                        this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(null, slcElement, z2, 0 == true ? 1 : 0, i2));
                                        slcTemplateCreateResult = new SlcTemplateCreateResult(0 == true ? 1 : 0, slcElement, z2, 0 == true ? 1 : 0, i2);
                                        listener.notifyTemplateCreate(slcTemplateCreateResult);
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r13 = slcElement;
                                        slcElement = r13;
                                        boolean z3 = false;
                                        int i3 = 509;
                                        this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(null, slcElement, z3, 0 == true ? 1 : 0, i3));
                                        listener.notifyTemplateCreate(new SlcTemplateCreateResult(0 == true ? 1 : 0, slcElement, z3, 0 == true ? 1 : 0, i3));
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    boolean z32 = false;
                                    int i32 = 509;
                                    this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(null, slcElement, z32, 0 == true ? 1 : 0, i32));
                                    listener.notifyTemplateCreate(new SlcTemplateCreateResult(0 == true ? 1 : 0, slcElement, z32, 0 == true ? 1 : 0, i32));
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                slcElement = null;
                                try {
                                    CatcherTrace.reportThrowable(th4, "c.b.a.sh.sl.pre1.slc1", "lotem", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th4;
                                        try {
                                            CloseableKt.closeFinally(inputStreamReader, th);
                                            throw th;
                                        } catch (Exception e2) {
                                            e = e2;
                                            CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.pre1.slc1", "lotem", "java/lang/Exception", ProfileManager.VERSION);
                                            SlcDebug.ensureNotReachHere(e, e.getMessage());
                                            boolean z22 = false;
                                            int i22 = 509;
                                            this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(null, slcElement, z22, 0 == true ? 1 : 0, i22));
                                            slcTemplateCreateResult = new SlcTemplateCreateResult(0 == true ? 1 : 0, slcElement, z22, 0 == true ? 1 : 0, i22);
                                            listener.notifyTemplateCreate(slcTemplateCreateResult);
                                            return;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            boolean z322 = false;
                                            int i322 = 509;
                                            this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(null, slcElement, z322, 0 == true ? 1 : 0, i322));
                                            listener.notifyTemplateCreate(new SlcTemplateCreateResult(0 == true ? 1 : 0, slcElement, z322, 0 == true ? 1 : 0, i322));
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            slcElement = null;
                        } catch (Throwable th8) {
                            th = th8;
                            slcElement = r13;
                            boolean z3222 = false;
                            int i3222 = 509;
                            this.LIZJ.put(createViewInfo.getUrl(), new SlcTemplateCreateResult(null, slcElement, z3222, 0 == true ? 1 : 0, i3222));
                            listener.notifyTemplateCreate(new SlcTemplateCreateResult(0 == true ? 1 : 0, slcElement, z3222, 0 == true ? 1 : 0, i3222));
                            throw th;
                        }
                        listener.notifyTemplateCreate(slcTemplateCreateResult);
                        return;
                    }
                } else {
                    SlcLogUtil.INSTANCE.e(new ALambdaS88S1000000_37(url, 8));
                }
            } catch (Throwable th9) {
                CatcherTrace.reportThrowable(th9, "c.b.a.sh.sl.pre1.slc1", "ggecmod", "java/lang/Throwable", ProfileManager.VERSION);
                SlcLogUtil.INSTANCE.e(new ALambdaS162S1100000_37(url, th9, 16));
                SlcDebug.ensureNotReachHere(th9, th9.getMessage());
            }
            SlcLogUtil.INSTANCE.e(AFLambdaS395S0000000_37.get$arr$(18));
            listener.notifyTemplateCreate(null);
            return;
        }
        listener.notifyTemplateCreate(new SlcTemplateCreateResult(null, template, false, 0 == true ? 1 : 0, 509));
    }
}
