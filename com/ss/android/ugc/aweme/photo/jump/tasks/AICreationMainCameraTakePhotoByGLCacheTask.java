package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.AbstractC753930Tb2;
import X.C0R8G;
import X.C0R93;
import X.C0R9E;
import X.C0RXM;
import X.C0T42;
import X.C1G59;
import X.C418540GMn;
import X.C697930RJc;
import X.C698080RJr;
import X.InterfaceC1759540vmP;
import X.InterfaceC688630Qt0;
import X.InterfaceC692890Qzs;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.photo.jump.tasks.AICreationMainCameraTakePhotoByGLCacheTask;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VERecorder;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS335S0300000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class AICreationMainCameraTakePhotoByGLCacheTask extends AbstractC753930Tb2 {
    public final IMediaController a;
    public final Function0<InterfaceC692890Qzs> b;
    public final Function0<InterfaceC688630Qt0> c;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C697930RJc) {
                if (next != null) {
                    C697930RJc c697930RJc = (C697930RJc) next;
                    LIZLLL(c697930RJc, new ALambdaS900S0100000_16(nodeCallback, 319), new ALambdaS335S0300000_16(this, c697930RJc, nodeCallback, 1));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.ShootPhotoParams");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AICreationMainCameraTakePhotoByGLCacheTask(IMediaController iMediaController, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = iMediaController;
        this.b = recordControlApi;
        this.c = stickerApi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0RJk, X.0vmP] */
    public final void LIZLLL(final C697930RJc c697930RJc, final Function1<? super C0R9E, Unit> function1, final Function2<? super Throwable, ? super Integer, Unit> function2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ?? r5 = new InterfaceC1759540vmP() { // from class: X.0RJk
            @Override // X.InterfaceC1759540vmP
            public final void LIZ(HashMap<String, String> infoMap) {
                Intrinsics.checkNotNullParameter(infoMap, "infoMap");
                InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LIZ.b.invoke();
                if (interfaceC692890QzsInvoke != null) {
                    interfaceC692890QzsInvoke.xR0(infoMap);
                }
            }
        };
        IMediaController iMediaController = this.a;
        if (iMediaController != 0) {
            iMediaController.LJIIZILJ(c697930RJc.LJI, c697930RJc.LIZJ, c697930RJc.LIZLLL, c697930RJc.LIZIZ, r5, c697930RJc.LJ, new VERecorder.IVEFrameShotScreenCallback() { // from class: X.0RJf
                /* JADX WARN: Type inference failed for: r12v2, types: [T, X.0R8G] */
                @Override // com.ss.android.vesdk.VERecorder.IVEFrameShotScreenCallback
                public final void onShotScreen(VEFrame vEFrame, int i) {
                    boolean z;
                    boolean z2;
                    VEFrame.FrameBase frame;
                    String effectId;
                    Effect currentEffect;
                    Effect currentEffect2;
                    int iIntValue;
                    VEFrame.FrameBase frame2;
                    String str;
                    String effectId2;
                    Effect currentEffect3;
                    Effect currentEffect4;
                    VEFrame.TextureDescFrame textureDescFrame;
                    final Integer numValueOf = Integer.valueOf(i);
                    C0RXM c0rxm = C0RXM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IVEFrameShotScreenCallback bitmap ret shotScreenForPhoto  callback invoked，veFrame:");
                    sb.append(vEFrame);
                    sb.append(", ret:");
                    sb.append(numValueOf);
                    C1G59.LJIILJJIL(c0rxm, "PhotoShoot", StringBuilderCache.release(sb));
                    boolean z3 = true;
                    if (vEFrame == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String strLJIIJ = null;
                    if (vEFrame != null && vEFrame.getFrame() != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (vEFrame != null) {
                        frame = vEFrame.getFrame();
                    } else {
                        frame = null;
                    }
                    boolean z4 = !(frame instanceof VEFrame.TextureDescFrame);
                    Object value = VEConfigCenter.getInstance().getValue("ve_shared_egl_context_for_camera_texture_to_editor").getValue();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("veAB check: value:");
                    sb2.append(value);
                    C1G59.LJIILJJIL(c0rxm, "PhotoShoot", StringBuilderCache.release(sb2));
                    if (!z && !z2 && !z4) {
                        Ref.ObjectRef<C0R8G> objectRef2 = objectRef;
                        C697930RJc c697930RJc2 = c697930RJc;
                        int i2 = c697930RJc2.LIZJ;
                        int i3 = c697930RJc2.LIZLLL;
                        String str2 = c697930RJc2.LJI;
                        String str3 = c697930RJc2.LJFF;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (vEFrame != null) {
                            frame2 = vEFrame.getFrame();
                        } else {
                            frame2 = null;
                        }
                        if ((frame2 instanceof VEFrame.TextureDescFrame) && (textureDescFrame = (VEFrame.TextureDescFrame) frame2) != null) {
                            str = textureDescFrame.a;
                        } else {
                            str = null;
                        }
                        objectRef2.element = new C0R8G(i2, i3, str2, null, str3, iIntValue, false, "gl_cache", str, null, 512);
                        C0R8G c0r8g = objectRef.element;
                        if (c0r8g != null) {
                            c0r8g.LJIIJ = jCurrentTimeMillis;
                            c0r8g.LJIIJJI = System.currentTimeMillis();
                        }
                        C0R8G c0r8g2 = objectRef.element;
                        if (c0r8g2 != null) {
                            c0r8g2.LJII = "gl_cache";
                        }
                        C1G59.LJIILJJIL(c0rxm, "PhotoShoot", "IVEFrameShotScreenCallback success frame is TextureDescFrame");
                        function1.invoke(new C0R9E(objectRef.element, null));
                        if (numValueOf == null || numValueOf.intValue() != 0) {
                            z3 = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.c.invoke();
                        if (interfaceC688630Qt0Invoke != null && (currentEffect4 = interfaceC688630Qt0Invoke.getCurrentEffect()) != null) {
                            effectId2 = currentEffect4.getEffectId();
                        } else {
                            effectId2 = null;
                        }
                        InterfaceC688630Qt0 interfaceC688630Qt0Invoke2 = this.c.invoke();
                        if (interfaceC688630Qt0Invoke2 != null && (currentEffect3 = interfaceC688630Qt0Invoke2.getCurrentEffect()) != null) {
                            strLJIIJ = C418540GMn.LJIIJ(currentEffect3);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ret error: ");
                        sb3.append(numValueOf);
                        C698080RJr.LIZJ("gl_cache", boolValueOf, numValueOf, true, true, false, effectId2, strLJIIJ, "infini_single_gl_cache_effect", StringBuilderCache.release(sb3));
                        return;
                    }
                    C1G59.LJIILJJIL(c0rxm, "PhotoShoot", "glcache is null, do normal shotScreen");
                    Boolean bool = Boolean.FALSE;
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke3 = this.c.invoke();
                    if (interfaceC688630Qt0Invoke3 != null && (currentEffect2 = interfaceC688630Qt0Invoke3.getCurrentEffect()) != null) {
                        effectId = currentEffect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    InterfaceC688630Qt0 interfaceC688630Qt0Invoke4 = this.c.invoke();
                    if (interfaceC688630Qt0Invoke4 != null && (currentEffect = interfaceC688630Qt0Invoke4.getCurrentEffect()) != null) {
                        strLJIIJ = C418540GMn.LJIIJ(currentEffect);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("originFrameIsNull:");
                    sb4.append(z);
                    sb4.append("textureDescFrameIsNull:");
                    sb4.append(z2);
                    sb4.append("typeError:");
                    sb4.append(z4);
                    sb4.append(",veAB check: value:");
                    sb4.append(value);
                    C698080RJr.LIZJ("gl_cache", bool, numValueOf, true, true, false, effectId, strLJIIJ, "infini_single_gl_cache_effect", StringBuilderCache.release(sb4));
                    final AICreationMainCameraTakePhotoByGLCacheTask aICreationMainCameraTakePhotoByGLCacheTask = this;
                    IMediaController iMediaController2 = aICreationMainCameraTakePhotoByGLCacheTask.a;
                    final C697930RJc c697930RJc3 = c697930RJc;
                    String str4 = c697930RJc3.LJI;
                    int i4 = c697930RJc3.LIZJ;
                    int i5 = c697930RJc3.LIZLLL;
                    Bitmap.CompressFormat compressFormat = c697930RJc3.LIZIZ;
                    final Function2<Throwable, Integer, Unit> function22 = function2;
                    final Ref.ObjectRef<C0R8G> objectRef3 = objectRef;
                    final long j = jCurrentTimeMillis;
                    final Function1<C0R9E, Unit> function12 = function1;
                    iMediaController2.LJJ(str4, i4, i5, compressFormat, null, new Function2<Bitmap, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.photo.jump.tasks.AICreationMainCameraTakePhotoByGLCacheTask$shotScreen$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0R8G] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num) {
                            boolean z5;
                            String effectId3;
                            String strLJIIJ2;
                            Effect currentEffect5;
                            Effect currentEffect6;
                            Bitmap bitmap2 = bitmap;
                            Integer num2 = num;
                            int iIntValue2 = 0;
                            if (bitmap2 != null && num2 != null && num2.intValue() == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            Boolean boolValueOf2 = Boolean.valueOf(z5);
                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke5 = aICreationMainCameraTakePhotoByGLCacheTask.c.invoke();
                            if (interfaceC688630Qt0Invoke5 != null && (currentEffect6 = interfaceC688630Qt0Invoke5.getCurrentEffect()) != null) {
                                effectId3 = currentEffect6.getEffectId();
                            } else {
                                effectId3 = null;
                            }
                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke6 = aICreationMainCameraTakePhotoByGLCacheTask.c.invoke();
                            if (interfaceC688630Qt0Invoke6 != null && (currentEffect5 = interfaceC688630Qt0Invoke6.getCurrentEffect()) != null) {
                                strLJIIJ2 = C418540GMn.LJIIJ(currentEffect5);
                            } else {
                                strLJIIJ2 = null;
                            }
                            C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, boolValueOf2, num2, effectId3, strLJIIJ2, true, true, true, "infini_single_normal_effect");
                            if (bitmap2 == null) {
                                function22.invoke(new JumpProgressRuntimeException.EffectFrameFetchError("shotScreenForTakePhoto error again when glcache is null "), -50001);
                            } else {
                                Ref.ObjectRef<C0R8G> objectRef4 = objectRef3;
                                C697930RJc c697930RJc4 = c697930RJc3;
                                int i6 = c697930RJc4.LIZJ;
                                int i7 = c697930RJc4.LIZLLL;
                                String str5 = c697930RJc4.LJI;
                                String str6 = c697930RJc4.LJFF;
                                Integer num3 = numValueOf;
                                if (num3 != null) {
                                    iIntValue2 = num3.intValue();
                                }
                                objectRef4.element = new C0R8G(i6, i7, str5, bitmap2, str6, iIntValue2, false, "gl_cache_error", null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
                                C0R8G c0r8g3 = objectRef3.element;
                                Intrinsics.checkNotNull(c0r8g3);
                                c0r8g3.LJIIJ = j;
                                C0R8G c0r8g4 = objectRef3.element;
                                Intrinsics.checkNotNull(c0r8g4);
                                c0r8g4.LJIIJJI = System.currentTimeMillis();
                                C1G59.LJIILJJIL(C0RXM.LIZIZ, "PhotoShoot", "bitmap ret shotScreenForPhoto by origin bitmap callback");
                                function12.invoke(new C0R9E(objectRef3.element, null));
                            }
                            return Unit.INSTANCE;
                        }
                    }, r5, c697930RJc.LJ, -1);
                }
            }, -1);
        }
    }
}
