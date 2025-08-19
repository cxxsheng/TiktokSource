package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator;

import X.C0HHR;
import X.C2296908sW;
import X.C817760Vvn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoPresenter$init$1", f = "CoCreatorInfoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoCreatorInfoPresenter$init$1 extends SuspendLambda implements Function2<C2296908sW, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CoCreatorInfoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorInfoPresenter$init$1(CoCreatorInfoPresenter coCreatorInfoPresenter, Continuation<? super CoCreatorInfoPresenter$init$1> continuation) {
        super(2, continuation);
        this.this$0 = coCreatorInfoPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoCreatorInfoPresenter$init$1 coCreatorInfoPresenter$init$1 = new CoCreatorInfoPresenter$init$1(this.this$0, continuation);
        coCreatorInfoPresenter$init$1.L$0 = obj;
        return coCreatorInfoPresenter$init$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C2296908sW c2296908sW, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c2296908sW, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.CharSequence] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2296908sW c2296908sW = (C2296908sW) this.L$0;
            CoCreatorStruct coCreatorStruct = (CoCreatorStruct) CollectionsKt___CollectionsKt.firstOrNull((List) c2296908sW.LIZJ);
            if (coCreatorStruct != null) {
                CoCreatorInfoPresenter coCreatorInfoPresenter = this.this$0;
                coCreatorInfoPresenter.getClass();
                CoCreatorInfoPresenter.LLLIILIL((SmartAvatarImageView) coCreatorInfoPresenter.getQuery().find(R.id.p7t).view(), coCreatorStruct.avatarThumb);
                AppCompatTextView appCompatTextView = (AppCompatTextView) coCreatorInfoPresenter.getQuery().find(R.id.p7v).view();
                appCompatTextView.setText(coCreatorStruct.nickname);
                View view = coCreatorInfoPresenter.getQuery().find(R.id.p7r).view();
                String string2 = appCompatTextView.getText().toString();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(coCreatorInfoPresenter, coCreatorStruct, 771));
                C0HHR.LIZ(view, string2);
                coCreatorInfoPresenter.LLLILZ(coCreatorStruct);
            }
            CoCreatorInfoPresenter coCreatorInfoPresenter2 = this.this$0;
            int i = c2296908sW.LIZLLL;
            List<CoCreatorStruct> coCreators = CollectionsKt___CollectionsKt.drop(c2296908sW.LIZJ, 1);
            coCreatorInfoPresenter2.getClass();
            Intrinsics.checkNotNullParameter(coCreators, "coCreators");
            View view2 = coCreatorInfoPresenter2.getQuery().find(R.id.p7e).view();
            int i2 = 8;
            if (i == 0) {
                view2.setVisibility(8);
            } else {
                view2.setVisibility(0);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) coCreatorInfoPresenter2.getQuery().find(R.id.p7a).view();
                ImageView imageView = (ImageView) coCreatorInfoPresenter2.getQuery().find(R.id.p7b).view();
                if (coCreators.size() > 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 31561);
                    sb.append(i);
                    sb.append((char) 20154);
                    appCompatTextView2.setText(StringBuilderCache.release(sb));
                    i2 = 0;
                }
                appCompatTextView2.setVisibility(i2);
                imageView.setVisibility(i2);
                CoCreatorStruct coCreatorStruct2 = (CoCreatorStruct) CollectionsKt___CollectionsKt.firstOrNull((List) coCreators);
                if (coCreatorStruct2 != null) {
                    SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) coCreatorInfoPresenter2.getQuery().find(R.id.p6__res_0x7f0a6b4a).view();
                    DuxTextView duxTextView = (DuxTextView) coCreatorInfoPresenter2.getQuery().find(R.id.p7c).view();
                    CoCreatorInfoPresenter.LLLIILIL(smartAvatarImageView, coCreatorStruct2.avatarThumb);
                    duxTextView.setText(coCreatorStruct2.nickname);
                    String str = "";
                    if (coCreators.size() > 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, coCreatorInfoPresenter2, 770));
                        StringBuilder sb2 = StringBuilderCache.get();
                        AhaUtil.Companion.getClass();
                        sb2.append(C817760Vvn.LJFF(R.string.__res_0x7f11551c));
                        CharSequence text = duxTextView.getText();
                        if (text == null) {
                            text = "";
                        }
                        sb2.append((Object) text);
                        ?? text2 = appCompatTextView2.getText();
                        if (text2 != 0) {
                            str = text2;
                        }
                        sb2.append((Object) str);
                        C0HHR.LIZ(view2, StringBuilderCache.release(sb2));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS4S0300000_2(smartAvatarImageView, coCreatorInfoPresenter2, coCreatorStruct2, 114));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS4S0300000_2(duxTextView, coCreatorInfoPresenter2, coCreatorStruct2, 115));
                        CharSequence text3 = duxTextView.getText();
                        if (text3 != null && (string = text3.toString()) != null) {
                            str = string;
                        }
                        C0HHR.LIZ(duxTextView, str);
                    }
                    coCreatorInfoPresenter2.LLLIL(coCreators, coCreatorStruct2, duxTextView);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
