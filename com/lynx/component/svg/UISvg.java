package com.lynx.component.svg;

import X.C1904790zYg;
import X.C1GZY;
import X.C1GZZ;
import X.C2335591GNu;
import X.C2338581GZh;
import X.C2338591GZi;
import X.C2338601GZj;
import X.C834320WhP;
import X.RunnableC2338551GZe;
import Y.AObjectS338S0100000_51;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.component.svg.parser.SVG;
import com.lynx.component.svg.parser.SVGParseException;
import com.lynx.component.svg.parser.SVGParser;
import com.lynx.serval.svg.SVGRender;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.core.ResManager;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.utils.StringUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class UISvg extends LynxUI<C834320WhP> {
    public volatile String mContent;
    public volatile boolean mContentChanged;
    public boolean mEnableServalSvg;
    public volatile C2338581GZh mOptions;
    public volatile SVG mSVG;
    public volatile SVGRender mSVGRender;
    public String mSrc;
    public C1904790zYg mSvgResourceManager;

    private void initSVGRender() {
        LynxThreadPool.getSvgRenderExecutor().execute(new RunnableC2338551GZe(this));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy():ui-svg hashCode:");
        sb.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        this.mSVGRender = null;
        recycleResources();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetach():ui-svg hashCode:");
        sb.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        recycleResources();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        if (this.mContentChanged && this.mEnableServalSvg) {
            this.mContentChanged = false;
            setServalSVGDrawable(this.mContent, true);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (!this.mEnableServalSvg && this.mContentChanged) {
            this.mContentChanged = false;
            LynxThreadPool.getSvgRenderExecutor().execute(new Runnable() { // from class: X.1GOL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iHashCode;
                    try {
                        SVG svgLIZJ = SVG.LIZJ(this.a.mContent);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPropsUpdated():svg hashCode:");
                        if (svgLIZJ == null) {
                            iHashCode = -1;
                        } else {
                            iHashCode = svgLIZJ.hashCode();
                        }
                        sb.append(iHashCode);
                        sb.append(" ui-svg hashCode:");
                        sb.append(this.a);
                        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
                        this.a.setDrawable(svgLIZJ);
                    } catch (SVGParseException e) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPropsUpdated():  the content is:");
                        sb2.append(this.a.mContent);
                        sb2.append("the error message is ");
                        sb2.append(e.toString());
                        LLog.e("lynx_UISvg", StringBuilderCache.release(sb2));
                    }
                }
            });
        }
    }

    public void recycleResources() {
        if (LynxEnv.inst().enableSvgAsync()) {
            LynxThreadPool.getSvgRenderExecutor().execute(new Runnable() { // from class: X.0zYk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recycleResourcesAsync():ui-svg hashCode:");
                    sb.append(this.a);
                    LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
                    this.a.mSvgResourceManager.LIZ();
                }
            });
        } else {
            this.mSvgResourceManager.LIZ();
        }
    }

    public void invalidateDrawable() {
        if (this.mEnableServalSvg) {
            setServalSVGDrawable(this.mContent, false);
        } else if (LynxEnv.inst().enableSvgAsync()) {
            LynxThreadPool.getSvgRenderExecutor().execute(new C1GZY(this));
        } else {
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GZa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.mSVG == null) {
                        return;
                    }
                    ((C834320WhP) this.a.mView).setImageDrawable(new C2338601GZj(this.a.mSVG, this.a.mOptions, this.a.mSvgResourceManager));
                    this.a.invalidate();
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        C2338581GZh c2338581GZh = this.mOptions;
        float width = getWidth();
        float height = getHeight();
        c2338581GZh.getClass();
        c2338581GZh.LIZ = new C2338591GZi(0.0f, 0.0f, width, height);
        if (this.mEnableServalSvg) {
            this.mContentChanged = true;
        } else {
            if (this.mSVG == null) {
                return;
            }
            LLog.i("lynx_UISvg", "onLayoutUpdated()");
            invalidateDrawable();
        }
    }

    private boolean tryDecodeBase64AndUpdate() {
        boolean z = false;
        if (this.mSrc.startsWith("data:image/svg+xml;base64")) {
            String str = new String(Base64.decode(this.mSrc.substring(26).getBytes(Charset.defaultCharset()), 0), Charset.defaultCharset());
            z = true;
            if (TextUtils.isEmpty(str)) {
                ((C834320WhP) this.mView).setImageDrawable(null);
                this.mContent = null;
                return true;
            }
            if (str.equals(this.mContent)) {
                return true;
            }
            this.mContent = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryDecodeBase64AndUpdate(): the src is ");
            sb.append(this.mSrc);
            sb.append(" the content:");
            sb.append(this.mContent);
            sb.append(" threadName:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(" ui-svg hashCode:");
            sb.append(this);
            LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
            LynxThreadPool.getSvgRenderExecutor().execute(new Runnable() { // from class: X.1GOK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iHashCode;
                    try {
                        SVG svgLIZJ = SVG.LIZJ(this.a.mContent);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryDecodeBase64AndUpdate(): svg hashCode:");
                        if (svgLIZJ == null) {
                            iHashCode = -1;
                        } else {
                            iHashCode = svgLIZJ.hashCode();
                        }
                        sb2.append(iHashCode);
                        sb2.append(" ui-svg hashCode:");
                        sb2.append(this.a);
                        LLog.i("lynx_UISvg", StringBuilderCache.release(sb2));
                        this.a.setDrawable(svgLIZJ);
                    } catch (SVGParseException e) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" tryDecodeBase64AndUpdate():");
                        sb3.append(e.toString());
                        sb3.append(" the content is:");
                        sb3.append(this.a.mContent);
                        LLog.e("lynx_UISvg", StringBuilderCache.release(sb3));
                    }
                }
            });
        }
        return z;
    }

    public void setResourceLoader(IXResourceLoader<XResourceLoadInfo> iXResourceLoader) {
        this.mSvgResourceManager.LIZLLL = iXResourceLoader;
    }

    private void postDrawableOnSVGThread(final SVG svg) {
        LynxThreadPool.getSvgRenderExecutor().execute(new Runnable() { // from class: X.1GOM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.executeDrawableSyncOnSVGThread(svg);
            }
        });
    }

    private void postDrawableOnUI(final SVG svg) {
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GZX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.mSVG = svg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("postDrawableOnUI(),option:");
                sb.append(this.b.mOptions.toString());
                sb.append(" svg hashCode:");
                sb.append(svg.hashCode());
                sb.append(" ui-svg hashCode:");
                sb.append(this.b);
                LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
                ((C834320WhP) this.b.mView).setImageDrawable(new C2338601GZj(svg, this.b.mOptions, this.b.mSvgResourceManager));
                this.b.invalidate();
                this.b.onLoadSuccess(svg);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C834320WhP createView(Context context) {
        return new C834320WhP(context);
    }

    @LynxProp(defaultBoolean = false, name = "enable-serval-svg")
    public void setEnableServalSvg(boolean z) {
        this.mEnableServalSvg = z;
        if (z && this.mSVGRender == null) {
            initSVGRender();
        }
    }

    public UISvg(LynxContext lynxContext) {
        super(lynxContext);
        this.mOptions = new C2338581GZh(lynxContext.getUIBody().getFontSize(), getFontSize());
        this.mSvgResourceManager = new C1904790zYg(lynxContext, this);
    }

    public void executeDrawableSyncOnSVGThread(final SVG svg) {
        this.mSVG = svg;
        if (this.mSVG == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeDrawableSyncOnSVGThread(),option:");
        sb.append(this.mOptions.toString());
        sb.append(" svg hashCode:");
        sb.append(svg.hashCode());
        sb.append(" ui-svg hashCode:");
        sb.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        final C2338601GZj c2338601GZj = new C2338601GZj(svg, this.mOptions, this.mSvgResourceManager);
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GZc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C834320WhP) this.c.mView).setImageDrawable(c2338601GZj);
                this.c.invalidate();
                this.c.onLoadSuccess(svg);
            }
        });
    }

    public void onLoadSuccess(SVG svg) {
        float height;
        float width;
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey(TrackLoadSettingsAtom.TYPE)) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), TrackLoadSettingsAtom.TYPE);
            if (svg == null) {
                height = getHeight();
            } else if (svg.LIZ != null) {
                height = svg.LIZ().LIZLLL;
            } else {
                throw new IllegalArgumentException("SVG document is empty");
            }
            lynxDetailEvent.addDetail("height", Float.valueOf(height));
            if (svg == null) {
                width = getWidth();
            } else if (svg.LIZ != null) {
                width = svg.LIZ().LIZJ;
            } else {
                throw new IllegalArgumentException("SVG document is empty");
            }
            lynxDetailEvent.addDetail("width", Float.valueOf(width));
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    public void postDrawable(SVG svg) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postDrawable(). threadName:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" svg hashCode:");
        if (svg != null) {
            iHashCode = svg.hashCode();
        } else {
            iHashCode = -1;
        }
        sb.append(iHashCode);
        sb.append(" ui-svg hashCode:");
        sb.append(this);
        sb.append(" isAsync:");
        sb.append(LynxEnv.inst().enableSvgAsync());
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        if (LynxEnv.inst().enableSvgAsync()) {
            postDrawableOnSVGThread(svg);
        } else {
            postDrawableOnUI(svg);
        }
    }

    @LynxProp(name = MiPushMessage.KEY_CONTENT)
    public void setContent(String str) {
        if (TextUtils.isEmpty(str)) {
            ((C834320WhP) this.mView).setImageDrawable(null);
            this.mContent = null;
            return;
        }
        if (str.equals(this.mContent)) {
            return;
        }
        this.mContent = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setContent:");
        sb.append(str);
        sb.append(" threadName:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" ui-svg hashCode:");
        sb.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        this.mContentChanged = true;
    }

    public void setDrawable(SVG svg) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDrawable(). threadName:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" svg hashCode:");
        if (svg != null) {
            iHashCode = svg.hashCode();
        } else {
            iHashCode = -1;
        }
        sb.append(iHashCode);
        sb.append(" ui-svg hashCode:");
        sb.append(this);
        sb.append(" isAsync:");
        sb.append(LynxEnv.inst().enableSvgAsync());
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        if (LynxEnv.inst().enableSvgAsync()) {
            executeDrawableSyncOnSVGThread(svg);
        } else {
            postDrawableOnUI(svg);
        }
    }

    @LynxProp(name = "src")
    public void setSource(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mSrc = null;
            ((C834320WhP) this.mView).setImageDrawable(null);
            return;
        }
        if (str.equals(this.mSrc)) {
            return;
        }
        this.mSrc = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSource(). the src:");
        sb.append(this.mSrc);
        sb.append(" threadName:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" ui-svg hashCode:");
        sb.append(this);
        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        if (tryDecodeBase64AndUpdate()) {
            return;
        }
        C1904790zYg c1904790zYg = this.mSvgResourceManager;
        String str2 = this.mSrc;
        final C2335591GNu c2335591GNu = new C2335591GNu(this);
        IXResourceLoader<XResourceLoadInfo> iXResourceLoader = c1904790zYg.LIZLLL;
        if (iXResourceLoader != null && str2 != null) {
            iXResourceLoader.loadResource(str2, new AObjectS338S0100000_51(c2335591GNu, 2), new Function2<Throwable, Boolean, Unit>() { // from class: X.1GNa
                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Throwable th, Boolean bool) {
                    ((C2335591GNu) c2335591GNu).LIZ(th.getMessage());
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        final String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(c1904790zYg.LIZIZ, str2);
        if (TextUtils.isEmpty(strRedirectUrl)) {
            c2335591GNu.LIZ("url is empty!");
        } else if (TextUtils.isEmpty(Uri.parse(strRedirectUrl).getScheme())) {
            c2335591GNu.LIZ("scheme is Empty!");
        } else {
            ResManager.inst().requestResource(new LynxResRequest(strRedirectUrl, c1904790zYg.LIZIZ.getLynxExtraData()), new LynxResCallback() { // from class: X.1GZU
                @Override // com.lynx.tasm.provider.LynxResCallback
                public final void onFailed(LynxResResponse lynxResResponse) {
                    ((C2335591GNu) c2335591GNu).LIZ(lynxResResponse.getReasonPhrase());
                }

                /* JADX WARN: Finally extract failed */
                @Override // com.lynx.tasm.provider.LynxResCallback
                public final void onSuccess(LynxResResponse lynxResResponse) throws Resources.NotFoundException, IOException, NumberFormatException {
                    String strStreamToString;
                    SVG svgLIZJ;
                    try {
                        strStreamToString = StringUtils.streamToString(lynxResResponse.getInputStream());
                    } catch (SVGParseException e) {
                        lynxResResponse.setReasonPhrase(e.toString());
                        LLog.DTHROW(new RuntimeException(e));
                    }
                    if (TextUtils.isEmpty(strStreamToString)) {
                        lynxResResponse.setReasonPhrase("data is empty!");
                        onFailed(lynxResResponse);
                        return;
                    }
                    if (strRedirectUrl.startsWith("res:///")) {
                        Context appContext = LynxEnv.inst().getAppContext();
                        int i = Integer.parseInt(strStreamToString);
                        Resources resources = appContext.getResources();
                        SVGParser sVGParser = new SVGParser();
                        InputStream inputStreamOpenRawResource = resources.openRawResource(i);
                        try {
                            svgLIZJ = sVGParser.LIZJ(inputStreamOpenRawResource);
                            try {
                                inputStreamOpenRawResource.close();
                            } catch (IOException unused) {
                            }
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenRawResource.close();
                            } catch (IOException unused2) {
                            }
                            throw th;
                        }
                    } else {
                        svgLIZJ = SVG.LIZJ(strStreamToString);
                    }
                    ((C2335591GNu) c2335591GNu).LIZ.postDrawable(svgLIZJ);
                }
            });
        }
    }

    private void setServalSVGDrawable(String str, boolean z) {
        LynxThreadPool.getSvgRenderExecutor().execute(new C1GZZ(this, str, z));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, rect);
        C2338581GZh c2338581GZh = this.mOptions;
        float width = getWidth();
        float height = getHeight();
        c2338581GZh.getClass();
        c2338581GZh.LIZ = new C2338591GZi(0.0f, 0.0f, width, height);
        if (this.mSVG != null && !this.mEnableServalSvg) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLayout() options：");
            sb.append(this.mOptions.toString());
            LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
            invalidateDrawable();
        }
    }
}
