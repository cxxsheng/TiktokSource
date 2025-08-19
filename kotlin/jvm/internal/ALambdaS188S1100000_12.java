package kotlin.jvm.internal;

import X.C501180JeL;
import X.C528790Khm;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.OwnerLiveStateRefreshTask;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS188S1100000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS188S1100000_12(String str, String str2, IAVInfoService.IGetInfoCallback<Integer> iGetInfoCallback) {
        super(0);
        this.$t = iGetInfoCallback;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS188S1100000_12(String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        ((CropActivity) aLambdaS188S1100000_12.l1).d4(aLambdaS188S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS188S1100000_12.l1, aLambdaS188S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS188S1100000_12.l1, aLambdaS188S1100000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        ((CropActivity) aLambdaS188S1100000_12.l1).w4(aLambdaS188S1100000_12.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS188S1100000_12 aLambdaS188S1100000_12) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", aLambdaS188S1100000_12.s0);
        jSONObject.put("outState", (Bundle) aLambdaS188S1100000_12.l1);
        jSONObject.put(LocationExtraDataTraceLogger.SDK_INT, Build.VERSION.SDK_INT);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        ComposerMobUtilKt.LIZ(aLambdaS188S1100000_12.s0, (Creation) aLambdaS188S1100000_12.l1, 2, "cancel login", 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        int iCheckMp3File = VEUtils.checkMp3File(aLambdaS188S1100000_12.s0);
        IAVInfoService.IGetInfoCallback iGetInfoCallback = (IAVInfoService.IGetInfoCallback) aLambdaS188S1100000_12.l1;
        if (iGetInfoCallback != null) {
            iGetInfoCallback.finish(Integer.valueOf(iCheckMp3File));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        String enterFrom = aLambdaS188S1100000_12.s0;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EcMob.LJIIIZ("agree_to_upload", enterFrom, false);
        ((Function1) aLambdaS188S1100000_12.l1).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        EcMob.LJIIIZ("agree_to_both", aLambdaS188S1100000_12.s0, false);
        ((ICloudAlbumPermissionCallback) aLambdaS188S1100000_12.l1).onDenied();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        String string = aLambdaS188S1100000_12.s0;
        if (string == null) {
            string = ((MediaCheckHelper) aLambdaS188S1100000_12.l1).LIZ.getString(R.string.__res_0x7f11637a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        CreativeStyleToastFactory.LIZJ(((MediaCheckHelper) aLambdaS188S1100000_12.l1).LIZ, string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        Collection<SessionInteract> collectionValues = ((OwnerLiveStateRefreshTask) aLambdaS188S1100000_12.l1).c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        String str = aLambdaS188S1100000_12.s0;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String conversationId = ((IMSessionInteract) next).LJIJI().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (Intrinsics.areEqual(str, conversationId)) {
                arrayList2.add(next);
            }
        }
        ((OwnerLiveStateRefreshTask) aLambdaS188S1100000_12.l1).a.batchRefresh(arrayList2, "readStateViewModel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS188S1100000_12 aLambdaS188S1100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        EcAlbumComponent.j.getClass();
        sb.append(EcAlbumComponent.l);
        sb.append(" [rename] success");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        EcMob.LJJIIJZLJL(String.valueOf(((EcAlbumComponent) aLambdaS188S1100000_12.l1).s0().LIZIZ), null, null, true);
        C528790Khm c528790KhmS0 = ((EcAlbumComponent) aLambdaS188S1100000_12.l1).s0();
        String str = aLambdaS188S1100000_12.s0;
        c528790KhmS0.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c528790KhmS0.LIZJ = str;
        EcAlbumComponent ecAlbumComponent = (EcAlbumComponent) aLambdaS188S1100000_12.l1;
        ((EcAssetListViewModel) ecAlbumComponent.d.getValue(ecAlbumComponent, EcAlbumComponent.k[0])).el1(aLambdaS188S1100000_12.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(EcAlbumComponent ecAlbumComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = ecAlbumComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(OwnerLiveStateRefreshTask ownerLiveStateRefreshTask, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = ownerLiveStateRefreshTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(CropActivity cropActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = cropActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(String str, MediaCheckHelper mediaCheckHelper, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = mediaCheckHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(String str, ICloudAlbumPermissionCallback iCloudAlbumPermissionCallback, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = iCloudAlbumPermissionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(String str, Creation creation, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS188S1100000_12(String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = bundle;
    }
}
