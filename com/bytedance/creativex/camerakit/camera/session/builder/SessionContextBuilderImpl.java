package com.bytedance.creativex.camerakit.camera.session.builder;

import X.InterfaceC705300Ren;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.context.Translate;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import java.lang.Enum;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public class SessionContextBuilderImpl<KEY extends Enum<KEY>> implements InterfaceC705300Ren<KEY> {
    public final boolean LIZ;
    public final Map<KProperty1<ICaptureSessionContext, Object>, Object> LIZIZ;
    public final Set<KProperty1<ICaptureSessionContext, Object>> LIZJ;

    public SessionContextBuilderImpl() {
        this(true);
    }

    @Override // X.InterfaceC705300Ren
    public final void LIZIZ(Boolean bool) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$enableCamera2Zsl$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJIILJJIL;
            }
        }, bool);
    }

    @Override // X.InterfaceC705300Ren
    public final void LIZJ(Boolean bool) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$enableZslStrategy$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJIILL;
            }
        }, bool);
    }

    public final void initCameraFacing(Integer num) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.initCameraFacing.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZ;
            }
        }, num);
    }

    public final Object LJII(PropertyReference1Impl propertyReference1Impl) {
        Intrinsics.checkNotNullParameter(propertyReference1Impl, "<this>");
        return LJ(propertyReference1Impl, null, null);
    }

    public final void fitMode(VEDisplaySettings.VEDisplayFitMode fitMode) {
        Intrinsics.checkNotNullParameter(fitMode, "fitMode");
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.fitMode.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJFF;
            }
        }, fitMode);
    }

    public final void previewRatio(PreviewRatio ratio) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.previewRatio.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJ;
            }
        }, ratio);
    }

    public final void previewStrategy(VECameraSettings.PREVIEW_SIZE_STRATEGY previewStrategy) {
        Intrinsics.checkNotNullParameter(previewStrategy, "previewStrategy");
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.previewStrategy.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJIIL;
            }
        }, previewStrategy);
    }

    public final void LJFF(Object obj) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("value could be null only when useDefaultParams is false, yet it is ");
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public SessionContextBuilderImpl(boolean z) {
        this.LIZ = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJ;
                }
            }, PreviewRatio.RATIO_9_TO_16);
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZJ;
                }
            }, new PreviewSize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H));
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZLLL;
                }
            }, new PreviewSize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H));
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZIZ;
                }
            }, new PreviewSize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H));
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJFF;
                }
            }, VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP);
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).getTranslate();
                }
            }, new Translate(0, 0));
            linkedHashMap.put(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$contextParams$1$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJIIL;
                }
            }, VECameraSettings.PREVIEW_SIZE_STRATEGY.DEFAULT);
        }
        this.LIZIZ = linkedHashMap;
        this.LIZJ = new LinkedHashSet();
    }

    public final void LJI(PropertyReference1Impl propertyReference1Impl, Object obj) {
        if (obj == null) {
            return;
        }
        this.LIZIZ.put(propertyReference1Impl, obj);
    }

    public final void fpsRange(Integer num, Integer num2) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.fpsRange.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJI;
            }
        }, num);
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.fpsRange.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJII;
            }
        }, num2);
    }

    public final void outputSize(int i, int i2) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.outputSize.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZIZ;
            }
        }, new PreviewSize(i, i2));
    }

    public final void previewSize(int i, int i2) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.previewSize.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZJ;
            }
        }, new PreviewSize(i, i2));
    }

    public final void renderSize(int i, int i2) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.renderSize.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZLLL;
            }
        }, new PreviewSize(i, i2));
    }

    public final void translate(int i, int i2) {
        LJI(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl.translate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).getTranslate();
            }
        }, new Translate(i, i2));
    }

    public final Object LJ(PropertyReference1Impl propertyReference1Impl, ICaptureSessionContext iCaptureSessionContext, Set set) {
        Object obj;
        Intrinsics.checkNotNullParameter(propertyReference1Impl, "<this>");
        if (iCaptureSessionContext != null) {
            if (set != null && set.contains(propertyReference1Impl)) {
                obj = propertyReference1Impl.get(iCaptureSessionContext);
            }
            return null;
        }
        obj = ((LinkedHashMap) this.LIZIZ).get(propertyReference1Impl);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final ICaptureSessionContext LIZLLL(ICaptureSessionContext iCaptureSessionContext, ICaptureSessionContext iCaptureSessionContext2, Set<? extends KProperty1<ICaptureSessionContext, ? extends Object>> set) {
        if (iCaptureSessionContext != null) {
            PreviewSize previewSize = (PreviewSize) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZIZ;
                }
            }, iCaptureSessionContext2, set);
            if (previewSize == null) {
                previewSize = iCaptureSessionContext.LIZIZ;
            }
            PreviewSize previewSize2 = (PreviewSize) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZJ;
                }
            }, iCaptureSessionContext2, set);
            if (previewSize2 == null) {
                previewSize2 = iCaptureSessionContext.LIZJ;
            }
            PreviewSize previewSize3 = (PreviewSize) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZLLL;
                }
            }, iCaptureSessionContext2, set);
            if (previewSize3 == null) {
                previewSize3 = iCaptureSessionContext.LIZLLL;
            }
            PreviewRatio previewRatio = (PreviewRatio) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJ;
                }
            }, iCaptureSessionContext2, set);
            if (previewRatio == null) {
                previewRatio = iCaptureSessionContext.LJ;
            }
            VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode = (VEDisplaySettings.VEDisplayFitMode) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJFF;
                }
            }, iCaptureSessionContext2, set);
            if (vEDisplayFitMode == null) {
                vEDisplayFitMode = iCaptureSessionContext.LJFF;
            }
            Integer num = (Integer) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LIZ;
                }
            }, iCaptureSessionContext2, set);
            if (num == null) {
                num = iCaptureSessionContext.LIZ;
            }
            Integer num2 = (Integer) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$7
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJI;
                }
            }, iCaptureSessionContext2, set);
            if (num2 == null) {
                num2 = iCaptureSessionContext.LJI;
            }
            Integer num3 = (Integer) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$8
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJII;
                }
            }, iCaptureSessionContext2, set);
            if (num3 == null) {
                num3 = iCaptureSessionContext.LJII;
            }
            Translate translate = (Translate) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).getTranslate();
                }
            }, iCaptureSessionContext2, set);
            if (translate == null) {
                translate = iCaptureSessionContext.getTranslate();
            }
            VECameraSettings.PREVIEW_SIZE_STRATEGY preview_size_strategy = (VECameraSettings.PREVIEW_SIZE_STRATEGY) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$10
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJIIL;
                }
            }, iCaptureSessionContext2, set);
            if (preview_size_strategy == null) {
                preview_size_strategy = iCaptureSessionContext.LJIIL;
            }
            Boolean bool = (Boolean) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$11
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJIILIIL;
                }
            }, iCaptureSessionContext2, set);
            if (bool == null) {
                bool = iCaptureSessionContext.LJIILIIL;
            }
            Boolean bool2 = (Boolean) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$12
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJIILJJIL;
                }
            }, iCaptureSessionContext2, set);
            if (bool2 == null) {
                bool2 = iCaptureSessionContext.LJIILJJIL;
            }
            Boolean bool3 = (Boolean) LJ(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$13
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((ICaptureSessionContext) obj).LJIILL;
                }
            }, iCaptureSessionContext2, set);
            if (bool3 == null) {
                bool3 = iCaptureSessionContext.LJIILL;
            }
            return ICaptureSessionContext.LIZ(iCaptureSessionContext, num, previewSize, previewSize2, previewSize3, previewRatio, vEDisplayFitMode, num2, num3, null, null, translate, preview_size_strategy, bool, bool2, bool3, 1792);
        }
        Object objLJII = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZIZ;
            }
        });
        LJFF(objLJII);
        Object objLJII2 = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZJ;
            }
        });
        LJFF(objLJII2);
        Object objLJII3 = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZLLL;
            }
        });
        LJFF(objLJII3);
        Object objLJII4 = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJ;
            }
        });
        LJFF(objLJII4);
        Object objLJII5 = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJFF;
            }
        });
        LJFF(objLJII5);
        Integer num4 = (Integer) LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LIZ;
            }
        });
        Integer num5 = (Integer) LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJI;
            }
        });
        Integer num6 = (Integer) LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJII;
            }
        });
        Object objLJII6 = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).getTranslate();
            }
        });
        LJFF(objLJII6);
        Object objLJII7 = LJII(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.builder.SessionContextBuilderImpl$asSessionContextActual$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ICaptureSessionContext) obj).LJIIL;
            }
        });
        LJFF(objLJII7);
        return new ICaptureSessionContext(num4, (PreviewSize) objLJII, (PreviewSize) objLJII2, (PreviewSize) objLJII3, (PreviewRatio) objLJII4, (VEDisplaySettings.VEDisplayFitMode) objLJII5, num5, num6, null, null, null, (Translate) objLJII6, (VECameraSettings.PREVIEW_SIZE_STRATEGY) objLJII7, null, null, null);
    }
}
