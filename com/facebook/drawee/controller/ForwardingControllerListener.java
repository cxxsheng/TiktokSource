package com.facebook.drawee.controller;

import X.C1883800z0p;
import android.graphics.drawable.Animatable;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.ab.ImageOptAB;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class ForwardingControllerListener<INFO> extends BaseControllerListener<INFO> {
    public final List<ControllerListener<? super INFO>> mListeners = new ArrayList(2);

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public synchronized void onFinalImageSet(String str, Object obj, Animatable animatable) {
        com_facebook_drawee_controller_ForwardingControllerListener_com_ss_android_ugc_aweme_lancet_FrescoLancet_onFinalImageSet(this, str, obj, animatable);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map) {
        com_facebook_drawee_controller_ForwardingControllerListener_com_ss_android_ugc_aweme_lancet_FrescoLancet_onFinalImageSet(this, str, obj, animatable, imageRequest, map);
    }

    public static <INFO> ForwardingControllerListener<INFO> create() {
        return new ForwardingControllerListener<>();
    }

    public synchronized void clearListeners() {
        this.mListeners.clear();
    }

    public static <INFO> ForwardingControllerListener<INFO> of(ControllerListener<? super INFO> controllerListener) {
        ForwardingControllerListener<INFO> forwardingControllerListenerCreate = create();
        forwardingControllerListenerCreate.addListener(controllerListener);
        return forwardingControllerListenerCreate;
    }

    public synchronized void addListener(ControllerListener<? super INFO> controllerListener) {
        this.mListeners.add(controllerListener);
    }

    public synchronized void removeListener(ControllerListener<? super INFO> controllerListener) {
        int iIndexOf = this.mListeners.indexOf(controllerListener);
        if (iIndexOf != -1) {
            this.mListeners.set(iIndexOf, null);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public synchronized void onRelease(String str) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null) {
                    controllerListener.onRelease(str);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onRelease", e);
            }
        }
    }

    private synchronized void onException(String str, Throwable th) {
    }

    public static <INFO> ForwardingControllerListener<INFO> of(ControllerListener<? super INFO> controllerListener, ControllerListener<? super INFO> controllerListener2) {
        ForwardingControllerListener<INFO> forwardingControllerListenerCreate = create();
        forwardingControllerListenerCreate.addListener(controllerListener);
        forwardingControllerListenerCreate.addListener(controllerListener2);
        return forwardingControllerListenerCreate;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public void onControllerStart(ImageRequest imageRequest, long j) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener instanceof C1883800z0p) {
                    ((C1883800z0p) controllerListener).onControllerStart(imageRequest, j);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onIntermediateImageFailed(String str, Throwable th) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageFailed(str, th);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public synchronized void onSubmit(String str, Object obj) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null) {
                    controllerListener.onSubmit(str, obj);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public synchronized void onFailure(String str, Throwable th) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null) {
                    controllerListener.onFailure(str, th);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public void onIntermediateImageSet(String str, INFO info) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageSet(str, info);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public synchronized void onRelease(String str, ImageRequest imageRequest) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener instanceof C1883800z0p) {
                    ((C1883800z0p) controllerListener).onRelease(str, imageRequest);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onRelease", e);
            }
        }
    }

    public synchronized void com_facebook_drawee_controller_ForwardingControllerListener__onFinalImageSet$___twin___(String str, INFO info, Animatable animatable) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null) {
                    controllerListener.onFinalImageSet(str, info, animatable);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public synchronized void onFailure(String str, ImageRequest imageRequest, Throwable th) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener instanceof C1883800z0p) {
                    ((C1883800z0p) controllerListener).onFailure(str, imageRequest, th);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public void onIntermediateImageSet(String str, INFO info, Animatable animatable) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener instanceof BaseControllerListener) {
                    ((BaseControllerListener) controllerListener).onIntermediateImageSet(str, info, animatable);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    public static void com_facebook_drawee_controller_ForwardingControllerListener_com_ss_android_ugc_aweme_lancet_FrescoLancet_onFinalImageSet(ForwardingControllerListener forwardingControllerListener, String str, Object obj, Animatable animatable) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            forwardingControllerListener.com_facebook_drawee_controller_ForwardingControllerListener__onFinalImageSet$___twin___(str, obj, animatable);
        } else if (!ImageOptAB.LIZ()) {
            forwardingControllerListener.com_facebook_drawee_controller_ForwardingControllerListener__onFinalImageSet$___twin___(str, obj, animatable);
        } else {
            UiThreadImmediateExecutorService.getInstance().execute(new FrescoLancet.WrappedRunnable((ArrayList) forwardingControllerListener.mListeners, str, obj, animatable, null, null, false));
        }
    }

    public void com_facebook_drawee_controller_ForwardingControllerListener__onFinalImageSet$___twin___(String str, INFO info, Animatable animatable, ImageRequest imageRequest, Map map) {
        int size = this.mListeners.size();
        for (int i = 0; i < size; i++) {
            try {
                ControllerListener<? super INFO> controllerListener = this.mListeners.get(i);
                if (controllerListener != null && (controllerListener instanceof C1883800z0p)) {
                    ((C1883800z0p) controllerListener).onFinalImageSet(str, info, animatable, imageRequest, map);
                }
            } catch (Exception e) {
                onException("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    public static void com_facebook_drawee_controller_ForwardingControllerListener_com_ss_android_ugc_aweme_lancet_FrescoLancet_onFinalImageSet(ForwardingControllerListener forwardingControllerListener, String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            forwardingControllerListener.com_facebook_drawee_controller_ForwardingControllerListener__onFinalImageSet$___twin___(str, obj, animatable, imageRequest, map);
        } else if (!ImageOptAB.LIZ()) {
            forwardingControllerListener.com_facebook_drawee_controller_ForwardingControllerListener__onFinalImageSet$___twin___(str, obj, animatable, imageRequest, map);
        } else {
            UiThreadImmediateExecutorService.getInstance().execute(new FrescoLancet.WrappedRunnable((ArrayList) forwardingControllerListener.mListeners, str, obj, animatable, imageRequest, map, true));
        }
    }
}
