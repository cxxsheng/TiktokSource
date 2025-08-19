package com.bytedance.bdp.appbase.snapshot;

import X.PixelCopyOnPixelCopyFinishedListenerC491560J9j;
import android.R;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS586S0200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class BdpSnapshotServiceImpl implements BdpSnapshotService {
    public static View LIZ(View view, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!z && view.getId() != 16908290 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup)) {
            View childAt = ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(childAt, "content.getChildAt(0)");
            return childAt;
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap, java.lang.Object] */
    @Override // com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService
    public final BdpSnapshotService.SnapshotResponse requestViewSnapshot(boolean z, View view, BdpSnapshotService.SnapshotRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        View viewLIZ = LIZ(view, z);
        if (viewLIZ.getWidth() != 0 && viewLIZ.getHeight() != 0) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewLIZ.getWidth(), viewLIZ.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(targetView.… Bitmap.Config.ARGB_8888)");
            objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            List<BdpSnapshotService.AbsSnapshotProcessor> processors = request.getProcessors();
            if (processors != null) {
                Iterator<T> it = processors.iterator();
                while (it.hasNext()) {
                    ((BdpSnapshotService.AbsSnapshotProcessor) it.next()).beforeSnapshot();
                }
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnMain();
            chainCreate.map(new ALambdaS586S0200000_10(viewLIZ, (View) objectRef, (Ref.ObjectRef<Bitmap>) 1)).getOrThrow();
            List<BdpSnapshotService.AbsSnapshotProcessor> processors2 = request.getProcessors();
            if (processors2 != null) {
                Iterator<T> it2 = processors2.iterator();
                while (it2.hasNext()) {
                    objectRef.element = ((BdpSnapshotService.AbsSnapshotProcessor) it2.next()).afterSnapshot((Bitmap) objectRef.element);
                }
            }
            return BdpSnapshotService.SnapshotResponse.Companion.buildSuccessResponse((Bitmap) objectRef.element);
        }
        return BdpSnapshotService.SnapshotResponse.Companion.buildFailResponse("decorView is invisible");
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, android.graphics.Bitmap, java.lang.Object] */
    @Override // com.bytedance.bdp.serviceapi.defaults.snapshot.BdpSnapshotService
    public final BdpSnapshotService.SnapshotResponse requestWindowSnapshot(boolean z, final Window window, final BdpSnapshotService.SnapshotRequest request) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(request, "request");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() != 0 && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() != 0) {
            View viewLIZ = LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, z);
            if (Build.VERSION.SDK_INT >= 26) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewLIZ.getWidth(), viewLIZ.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(targetView.… Bitmap.Config.ARGB_8888)");
                objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                List<BdpSnapshotService.AbsSnapshotProcessor> processors = request.getProcessors();
                if (processors != null) {
                    Iterator<T> it = processors.iterator();
                    while (it.hasNext()) {
                        ((BdpSnapshotService.AbsSnapshotProcessor) it.next()).beforeSnapshot();
                    }
                }
                return (BdpSnapshotService.SnapshotResponse) Chain.Companion.create().map(new Function2<Flow, Object, BdpSnapshotService.SnapshotResponse>() { // from class: com.bytedance.bdp.appbase.snapshot.BdpSnapshotServiceImpl.requestWindowSnapshot.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public static void LIZ(Window window2, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC491560J9j pixelCopyOnPixelCopyFinishedListenerC491560J9j, TransmitHandler transmitHandler) {
                        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                            PixelCopy.request(window2, bitmap, pixelCopyOnPixelCopyFinishedListenerC491560J9j, transmitHandler);
                            return;
                        }
                        Object[] objArr = {window2, bitmap, pixelCopyOnPixelCopyFinishedListenerC491560J9j, transmitHandler};
                        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                            PixelCopy.request(window2, bitmap, pixelCopyOnPixelCopyFinishedListenerC491560J9j, transmitHandler);
                            return;
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                        extraInfo.setHashTokenValue(-293766893);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                        PixelCopy.request(window2, bitmap, pixelCopyOnPixelCopyFinishedListenerC491560J9j, transmitHandler);
                    }

                    /* JADX WARN: Type inference failed for: r2v2, types: [X.0J9j] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ BdpSnapshotService.SnapshotResponse invoke(Flow flow, Object obj) {
                        Flow map = flow;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        final PuppetValue puppetValueSuspendChain = map.suspendChain();
                        try {
                            Window window2 = window;
                            final Ref.ObjectRef<Bitmap> objectRef2 = objectRef;
                            Bitmap bitmap = objectRef2.element;
                            final BdpSnapshotService.SnapshotRequest snapshotRequest = request;
                            ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0J9j
                                /* JADX WARN: Type inference failed for: r0v12, types: [T, android.graphics.Bitmap] */
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i) {
                                    if (i == 0) {
                                        List<BdpSnapshotService.AbsSnapshotProcessor> processors2 = snapshotRequest.getProcessors();
                                        if (processors2 != null) {
                                            Ref.ObjectRef<Bitmap> objectRef3 = objectRef2;
                                            Iterator<T> it2 = processors2.iterator();
                                            while (it2.hasNext()) {
                                                objectRef3.element = ((BdpSnapshotService.AbsSnapshotProcessor) it2.next()).afterSnapshot(objectRef3.element);
                                            }
                                        }
                                        puppetValueSuspendChain.resume(BdpSnapshotService.SnapshotResponse.Companion.buildSuccessResponse(objectRef2.element));
                                        return;
                                    }
                                    PuppetValue<BdpSnapshotService.SnapshotResponse> puppetValue = puppetValueSuspendChain;
                                    BdpSnapshotService.SnapshotResponse.Companion companion = BdpSnapshotService.SnapshotResponse.Companion;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("pixel copy failed, result code: ");
                                    sb.append(i);
                                    puppetValue.resume(companion.buildFailResponse(StringBuilderCache.release(sb)));
                                }
                            };
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "BdpSnapshotServiceImpl$requestWindowSnapshot$2_invoke");
                            LIZ(window2, bitmap, r2, transmitHandler);
                            return (BdpSnapshotService.SnapshotResponse) puppetValueSuspendChain.suspend();
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.app.snapshot.BdpSnapshotServiceImpl$requestWindowSnapshot$2", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            BdpSnapshotService.SnapshotResponse.Companion companion = BdpSnapshotService.SnapshotResponse.Companion;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pixel copy failed with exception: ");
                            sb.append(e);
                            return companion.buildFailResponse(StringBuilderCache.release(sb));
                        }
                    }
                }).getOrThrow();
            }
            return requestViewSnapshot(z, viewLIZ, request);
        }
        return BdpSnapshotService.SnapshotResponse.Companion.buildFailResponse("decorView is invisible");
    }
}
