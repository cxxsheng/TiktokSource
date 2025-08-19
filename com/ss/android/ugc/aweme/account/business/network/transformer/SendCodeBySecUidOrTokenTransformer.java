package com.ss.android.ugc.aweme.account.business.network.transformer;

import X.C793720Uy7;
import X.C793730Uy8;
import X.C794160Uyp;
import X.InterfaceC793810UyG;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.PhoneRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class SendCodeBySecUidOrTokenTransformer implements MaybeOnSubscribe<CommonRequestResponse> {
    public final BaseAccountFlowFragment LIZ;
    public final Params LIZIZ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer$subscribe$1", f = "SendCodeBySecUidOrTokenTransformer.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer$subscribe$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C793720Uy7 $originCall;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C793720Uy7 c793720Uy7, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$originCall = c793720Uy7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SendCodeBySecUidOrTokenTransformer.this.new AnonymousClass1(this.$originCall, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CommonRequestResponse commonRequestResponse;
            Object objLIZ = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objLIZ);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objLIZ);
                IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
                InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
                commonRequestResponse = null;
                if (interfaceC793810UyG != null) {
                    Params params = SendCodeBySecUidOrTokenTransformer.this.LIZIZ;
                    C794160Uyp c794160Uyp = new C794160Uyp("", params.c, null, -1, null, null, null, null, null, null, null, params.d, params.e, params.f, params.g, params.h, 15360);
                    this.label = 1;
                    objLIZ = interfaceC793810UyG.LIZ(c794160Uyp, null, this);
                    if (objLIZ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$originCall.onResponse(commonRequestResponse);
                return Unit.INSTANCE;
            }
            commonRequestResponse = (CommonRequestResponse) objLIZ;
            this.$originCall.onResponse(commonRequestResponse);
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter<CommonRequestResponse> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mobile", ""), TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("code", ""));
        mapMutableMapOf.putAll(C793730Uy8.LIZ(this.LIZIZ));
        C793720Uy7 c793720Uy7 = new C793720Uy7(emitter, this);
        if (!PhoneRelatedRequestUseSaaSOpt.LIZ()) {
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/mobile/send_code/v1/", mapMutableMapOf, c793720Uy7);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZ), null, null, new AnonymousClass1(c793720Uy7, null), 3, null);
        }
    }

    public SendCodeBySecUidOrTokenTransformer(BaseAccountFlowFragment fragment, Params params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = fragment;
        this.LIZIZ = params;
    }

    public static final class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new Parcelable.Creator<Params>() { // from class: X.0Uy9
            @Override // android.os.Parcelable.Creator
            public final SendCodeBySecUidOrTokenTransformer.Params[] newArray(int i) {
                return new SendCodeBySecUidOrTokenTransformer.Params[i];
            }

            @Override // android.os.Parcelable.Creator
            public final SendCodeBySecUidOrTokenTransformer.Params createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SendCodeBySecUidOrTokenTransformer.Params(Scene.valueOf(parcel.readString()), Step.valueOf(parcel.readString()), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }
        };
        public final Scene a;
        public final Step b;
        public final int c;
        public final String d;
        public final String e;
        public final String f;
        public final String g;
        public final String h;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return this.a == params.a && this.b == params.b && this.c == params.c && Intrinsics.areEqual(this.d, params.d) && Intrinsics.areEqual(this.e, params.e) && Intrinsics.areEqual(this.f, params.f) && Intrinsics.areEqual(this.g, params.g) && Intrinsics.areEqual(this.h, params.h);
        }

        public final int hashCode() {
            int iHashCode = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31;
            String str = this.e;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.g;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.h;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Params(scene=");
            sb.append(this.a);
            sb.append(", step=");
            sb.append(this.b);
            sb.append(", scenario=");
            sb.append(this.c);
            sb.append(", secUid=");
            sb.append(this.d);
            sb.append(", shareLoginToken=");
            sb.append(this.e);
            sb.append(", clientPackage=");
            sb.append(this.f);
            sb.append(", clientSignature=");
            sb.append(this.g);
            sb.append(", tokenVerifier=");
            sb.append(this.h);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.a.name());
            dest.writeString(this.b.name());
            dest.writeInt(this.c);
            dest.writeString(this.d);
            dest.writeString(this.e);
            dest.writeString(this.f);
            dest.writeString(this.g);
            dest.writeString(this.h);
        }

        public Params(Scene scene, Step step, int i, String secUid, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(secUid, "secUid");
            this.a = scene;
            this.b = step;
            this.c = i;
            this.d = secUid;
            this.e = str;
            this.f = str2;
            this.g = str3;
            this.h = str4;
        }
    }
}
