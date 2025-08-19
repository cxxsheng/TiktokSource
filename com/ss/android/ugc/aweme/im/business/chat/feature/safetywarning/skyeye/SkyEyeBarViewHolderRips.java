package com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye;

import X.C20541515Ji;
import X.InterfaceC20541715Jk;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityButtonConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class SkyEyeBarViewHolderRips {
    public final View LIZ;
    public final SkyEyeBarLogic LIZIZ;
    public final LifecycleCoroutineScope LIZJ;
    public final DuxImageView LIZLLL;
    public final RemoteImageView LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public final DuxTextView LJII;
    public final DuxTextView LJIIIIZZ;

    public final void LIZ(DuxTextView duxTextView, final ImSecurityButtonConfig imSecurityButtonConfig, final C20541515Ji c20541515Ji) {
        if (imSecurityButtonConfig != null && !TextUtils.isEmpty(imSecurityButtonConfig.LJII())) {
            duxTextView.setVisibility(0);
            duxTextView.setText(imSecurityButtonConfig.LJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, SkyEyeBarViewHolderRips$bindButton$1.class.getName());
                        LIZ(this, view);
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1$1", f = "SkyEyeBarViewHolderRips.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1$1, reason: invalid class name */
                /* loaded from: classes19.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ C20541515Ji $chatBarConfig;
                    public final /* synthetic */ WeakReference<View> $itemViewRef;
                    public final /* synthetic */ String $reportValue;
                    public final /* synthetic */ List<String> $schemeList;
                    public int label;
                    public final /* synthetic */ SkyEyeBarViewHolderRips this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(List<String> list, WeakReference<View> weakReference, C20541515Ji c20541515Ji, String str, SkyEyeBarViewHolderRips skyEyeBarViewHolderRips, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$schemeList = list;
                        this.$itemViewRef = weakReference;
                        this.$chatBarConfig = c20541515Ji;
                        this.$reportValue = str;
                        this.this$0 = skyEyeBarViewHolderRips;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$schemeList, this.$itemViewRef, this.$chatBarConfig, this.$reportValue, this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            IMSecuritySchemeHelper iMSecuritySchemeHelper = IMSecuritySchemeHelper.LIZ;
                            List<String> list = this.$schemeList;
                            final WeakReference<View> weakReference = this.$itemViewRef;
                            final C20541515Ji c20541515Ji = this.$chatBarConfig;
                            final String str = this.$reportValue;
                            final SkyEyeBarViewHolderRips skyEyeBarViewHolderRips = this.this$0;
                            InterfaceC20541715Jk interfaceC20541715Jk = 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0022: CONSTRUCTOR (r4v0 'interfaceC20541715Jk' X.15Jk) = 
                                  (r3v0 'weakReference' java.lang.ref.WeakReference<android.view.View> A[DONT_INLINE])
                                  (r2v0 'c20541515Ji' X.15Ji A[DONT_INLINE])
                                  (r1v0 'str' java.lang.String A[DONT_INLINE])
                                  (r0v1 'skyEyeBarViewHolderRips' com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips A[DONT_INLINE])
                                 A[DECLARE_VAR, MD:(java.lang.ref.WeakReference<android.view.View>, X.15Ji, java.lang.String, com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips):void (m)] (LINE:17039394) call: X.15Jj.<init>(java.lang.ref.WeakReference, X.15Ji, java.lang.String, com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips):void type: CONSTRUCTOR in method: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1.1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes19.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: X.15Jj, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 21 more
                                */
                            /*
                                this = this;
                                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r9.label
                                r7 = 1
                                if (r0 == 0) goto L11
                                if (r0 != r7) goto L2e
                                kotlin.ResultKt.throwOnFailure(r10)
                            Le:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L11:
                                kotlin.ResultKt.throwOnFailure(r10)
                                com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper r6 = com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper.LIZ
                                java.util.List<java.lang.String> r5 = r9.$schemeList
                                X.15Jj r4 = new X.15Jj
                                java.lang.ref.WeakReference<android.view.View> r3 = r9.$itemViewRef
                                X.15Ji r2 = r9.$chatBarConfig
                                java.lang.String r1 = r9.$reportValue
                                com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips r0 = r9.this$0
                                r4.<init>(r3, r2, r1, r0)
                                r9.label = r7
                                java.lang.Object r0 = r6.LIZIZ(r5, r4, r9)
                                if (r0 != r8) goto Le
                                return r8
                            L2e:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:31:0x00f6  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1 r17, android.view.View r18) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 450
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1.LIZ(com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarViewHolderRips$bindButton$1, android.view.View):void");
                    }
                });
                return;
            }
            duxTextView.setVisibility(8);
        }

        public SkyEyeBarViewHolderRips(View itemView, SkyEyeBarLogic skyEyeBarLogic, LifecycleCoroutineScope lifecycleScope) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            Intrinsics.checkNotNullParameter(skyEyeBarLogic, "skyEyeBarLogic");
            Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
            this.LIZ = itemView;
            this.LIZIZ = skyEyeBarLogic;
            this.LIZJ = lifecycleScope;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_close);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.LIZLLL = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_title_icon);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.LJ = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.LJFF = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_content);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.LJI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1to_res_0x7f0ab4da);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.LJII = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_button_2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.LJIIIIZZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        }
    }
