package com.bytedance.kmp.live.ug.livetab.skylight.paster.vm;

import X.C384470Eva;
import X.C384840EwB;
import X.InterfaceC384440EvX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabPasterData;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import java.util.HashMap;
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

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel$onPasterClick$1", f = "SkyLightPasterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkyLightPasterViewModel$onPasterClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LiveTabPasterData $info;
    public int label;
    public final /* synthetic */ SkyLightPasterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyLightPasterViewModel$onPasterClick$1(LiveTabPasterData liveTabPasterData, SkyLightPasterViewModel skyLightPasterViewModel, Continuation<? super SkyLightPasterViewModel$onPasterClick$1> continuation) {
        super(2, continuation);
        this.$info = liveTabPasterData;
        this.this$0 = skyLightPasterViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkyLightPasterViewModel$onPasterClick$1(this.$info, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        InterfaceC384440EvX interfaceC384440EvX;
        String str3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LiveTabPasterData liveTabPasterData = this.$info;
            int i = 0;
            if (liveTabPasterData != null && (str3 = liveTabPasterData.LJ) != null) {
                this.this$0.getClass();
                if (str3.length() != 0) {
                    C384840EwB.LIZIZ.LJIJJ(str3, false);
                }
            }
            LiveTabPasterData paster = this.$info;
            Intrinsics.checkNotNullParameter(paster, "paster");
            HashMap map = new HashMap();
            int i2 = paster.LIZ;
            String str4 = "my_program";
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        str = "my_program";
                    } else {
                        str = "";
                    }
                } else {
                    str = "my_history";
                }
            } else {
                str = "my_follow";
            }
            map.put("module_name", str);
            if (paster.LJFF) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("is_onlive", str2);
            String str5 = paster.LIZLLL;
            str5.toString();
            map.put("tag_text", str5);
            if (paster.LIZ == 3) {
                if (!paster.LJFF) {
                    str4 = "vs_match";
                }
                map.put("to_page", str4);
            }
            KMPLiveTabMobHelper.LJIIJ("livesdk_tab_module_click", map);
            C384470Eva c384470Eva = this.this$0.LIZLLL;
            if (c384470Eva != null && (liveTabSkylightEnvironment = c384470Eva.LIZIZ) != null && (interfaceC384440EvX = liveTabSkylightEnvironment.LIZJ) != null) {
                int i3 = this.$info.LIZ;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            i = -1;
                        }
                    } else {
                        i = 2;
                    }
                } else {
                    i = 3;
                }
                interfaceC384440EvX.LIZJ(i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
