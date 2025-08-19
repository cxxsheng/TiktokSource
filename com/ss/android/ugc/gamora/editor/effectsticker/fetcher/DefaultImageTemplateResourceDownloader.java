package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.AbstractC772000U9z;
import X.C0S5E;
import X.C0U8U;
import X.C1766520vxf;
import X.C771660U8r;
import X.C771930U9s;
import X.C772280UBb;
import X.InterfaceC378960Emh;
import X.InterfaceC431510GpG;
import X.InterfaceC431780Gph;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEImageTemplateEffectUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes11.dex */
public final class DefaultImageTemplateResourceDownloader implements InterfaceC431780Gph {
    public final Lazy LIZ;

    public DefaultImageTemplateResourceDownloader() {
        C1766520vxf.LIZ.LIZ();
        NLEImageTemplateEffectUtil.LIZ(C772280UBb.LIZLLL);
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(905));
    }

    @Override // X.InterfaceC431780Gph
    public final void LIZ(final ImageEffect effect, final C771930U9s c771930U9s) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        c771930U9s.onStart(effect);
        ((ImageTemplateResourceDownload) this.LIZ.getValue()).LIZ(effect.getTemplateItem(), new InterfaceC378960Emh<AbstractC772000U9z>() { // from class: X.0U9u
            @Override // X.InterfaceC378960Emh
            public final void onComplete(AbstractC772000U9z abstractC772000U9z) {
                AbstractC772000U9z result = abstractC772000U9z;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof C771980U9x) {
                    effect.setResourceInfo(((C771980U9x) result).LIZ);
                    IFetchEffectListener iFetchEffectListener = c771930U9s;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onSuccess(effect);
                    }
                }
                C0S5E.LIZJ.LIZ("[download] end download!");
            }
        });
    }

    @Override // X.InterfaceC431780Gph
    public final void LIZIZ(final Effect effect, final InterfaceC431510GpG interfaceC431510GpG) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C0S5E c0s5e = C0S5E.LIZJ;
        c0s5e.LIZ("[download] start download!");
        TemplateItem templateItem = null;
        if (!(effect instanceof ImageEffect)) {
            c0s5e.LJ("[download] error is not image template");
            interfaceC431510GpG.onFailed(effect, new ExceptionResult(-1), null);
            return;
        }
        final ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
        if (imageEffectLIZ != null) {
            imageEffectLIZ.setDownLoadStartTime(System.currentTimeMillis());
        }
        C0U8U.LIZJ(imageEffectLIZ);
        if (imageEffectLIZ != null && imageEffectLIZ.getResourceInfo() != null) {
            imageEffectLIZ.setDownLoadEndTime(System.currentTimeMillis());
            ResourceInfo resourceInfo = imageEffectLIZ.getResourceInfo();
            if (resourceInfo != null) {
                resourceInfo.setZipCache(true);
            }
            ResourceInfo resourceInfo2 = imageEffectLIZ.getResourceInfo();
            if (resourceInfo2 != null) {
                resourceInfo2.setResCache(true);
            }
            C0U8U.LJFF(imageEffectLIZ, true);
            interfaceC431510GpG.onSuccess(effect, null);
            return;
        }
        ImageTemplateResourceDownload imageTemplateResourceDownload = (ImageTemplateResourceDownload) this.LIZ.getValue();
        if (imageEffectLIZ != null) {
            templateItem = imageEffectLIZ.getTemplateItem();
        }
        imageTemplateResourceDownload.LIZ(templateItem, new InterfaceC378960Emh<AbstractC772000U9z>() { // from class: X.0U9t
            @Override // X.InterfaceC378960Emh
            public final void onComplete(AbstractC772000U9z abstractC772000U9z) {
                final AbstractC772000U9z result = abstractC772000U9z;
                Intrinsics.checkNotNullParameter(result, "result");
                ImageEffect imageEffect = imageEffectLIZ;
                if (imageEffect != null) {
                    imageEffect.setDownLoadEndTime(System.currentTimeMillis());
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DefaultImageTemplateResourceDownloader$download$1_onComplete");
                final ImageEffect imageEffect2 = imageEffectLIZ;
                final C0RVP c0rvp = interfaceC431510GpG;
                final Effect effect2 = effect;
                transmitHandler.post(new Runnable() { // from class: X.0U9v
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC772000U9z abstractC772000U9z2 = result;
                        if (abstractC772000U9z2 instanceof C771980U9x) {
                            ImageEffect imageEffect3 = imageEffect2;
                            if (imageEffect3 != null) {
                                imageEffect3.setResourceInfo(((C771980U9x) abstractC772000U9z2).LIZ);
                            }
                            C0U8U.LJFF(imageEffect2, true);
                            C0RVP c0rvp2 = c0rvp;
                            if (c0rvp2 != null) {
                                c0rvp2.onSuccess(effect2, null);
                            }
                        } else if (abstractC772000U9z2 instanceof C771990U9y) {
                            C0U8U.LJFF(imageEffect2, false);
                            C0RVP c0rvp3 = c0rvp;
                            if (c0rvp3 != null) {
                                Effect effect3 = effect2;
                                ExceptionResult exceptionResult = new ExceptionResult(((C771990U9y) result).LIZ);
                                exceptionResult.setMsg(((C771990U9y) result).LIZIZ);
                                c0rvp3.onFailed(effect3, exceptionResult, null);
                            }
                        } else if (abstractC772000U9z2 instanceof C0UA0) {
                            C0RVP c0rvp4 = c0rvp;
                            if (c0rvp4 != null) {
                                c0rvp4.onProgress(effect2, (int) ((C0UA0) abstractC772000U9z2).LIZ, null);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        C0S5E c0s5e2 = C0S5E.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[download] end download! ");
                        sb.append(result);
                        c0s5e2.LIZ(StringBuilderCache.release(sb));
                    }
                });
            }
        });
    }

    public final void LIZJ(String str, final Function1<? super ResourceInfo, Unit> listener) {
        boolean z;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            listener.invoke(null);
            return;
        }
        TemplateItem templateItem = (TemplateItem) GsonUtil.fromJson(str, TemplateItem.class);
        ImageTemplateResourceDownload imageTemplateResourceDownload = (ImageTemplateResourceDownload) this.LIZ.getValue();
        Long lLIZJ = templateItem.LIZJ();
        Intrinsics.checkNotNull(lLIZJ);
        long jLongValue = lLIZJ.longValue();
        String strLIZIZ = templateItem.LIZIZ();
        InterfaceC378960Emh<ResourceInfo> interfaceC378960Emh = new InterfaceC378960Emh<ResourceInfo>() { // from class: X.0U9w
            @Override // X.InterfaceC378960Emh
            public final void onComplete(ResourceInfo resourceInfo) {
                Function1<ResourceInfo, Unit> function1 = listener;
                if (function1 != null) {
                    function1.invoke(resourceInfo);
                }
                C0S5E.LIZJ.LIZ("[download] end download!");
            }
        };
        imageTemplateResourceDownload.getClass();
        if (imageTemplateResourceDownload.b.containsKey(String.valueOf(jLongValue))) {
            Job job = imageTemplateResourceDownload.b.get(String.valueOf(jLongValue));
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            imageTemplateResourceDownload.b.remove(String.valueOf(jLongValue));
        }
        imageTemplateResourceDownload.b.put(String.valueOf(jLongValue), BuildersKt__Builders_commonKt.launch$default(imageTemplateResourceDownload, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageTemplateResourceDownload$download$applyJob$1(interfaceC378960Emh, imageTemplateResourceDownload, jLongValue, strLIZIZ, null), 2, null));
    }
}
