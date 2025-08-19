package kotlin.jvm.internal;

import X.C0IQ9;
import X.C845450WzM;
import X.C859220XgT;
import X.InterfaceC391130FFc;
import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.timon.permission_keeper.timon_system.SettingPageIntentSystem;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.custom.LunaCustomPlayerViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDPlayerBaseViewModel;
import com.ss.android.ugc.aweme.dsp.playpage.mainpage.MainPlayerViewModel;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerViewModel;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class ALambdaS90S0110000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        TimonPipeline timonPipeline = (TimonPipeline) obj;
        if (aLambdaS90S0110000_20.z1) {
            TimonPipeline.addSystem$default(timonPipeline, (TimonSystem) new SettingPageIntentSystem((Context) aLambdaS90S0110000_20.l0), (String) null, true, (Function0) null, 10, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        if (aLambdaS90S0110000_20.z1) {
            ((LunaCustomPlayerViewModel) aLambdaS90S0110000_20.l0).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        if (aLambdaS90S0110000_20.z1) {
            ((MDPlayerBaseViewModel) aLambdaS90S0110000_20.l0).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        if (aLambdaS90S0110000_20.z1) {
            ((MainPlayerViewModel) aLambdaS90S0110000_20.l0).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        if (aLambdaS90S0110000_20.z1) {
            ((MDLunaMainPlayerViewModel) aLambdaS90S0110000_20.l0).e.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115737));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS90S0110000_20.z1) {
            it.setBackground(ContextCompat.getDrawable(((C845450WzM) aLambdaS90S0110000_20.l0).LIZ.getRootView().getContext(), R.color.__res_0x7f060049));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        int size;
        EzPagingResult.Success success;
        List<Value> list;
        C859220XgT build = (C859220XgT) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        T t2 = ((Ref.ObjectRef) aLambdaS90S0110000_20.l0).element;
        t2.getClass();
        build.LIZ = t2 instanceof EzPagingResult.Success;
        T t3 = ((Ref.ObjectRef) aLambdaS90S0110000_20.l0).element;
        if ((t3 instanceof EzPagingResult.Success) && (success = (EzPagingResult.Success) t3) != null && (list = success.LIZJ) != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        build.LIZIZ = size;
        build.LIZJ = !aLambdaS90S0110000_20.z1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS90S0110000_20 aLambdaS90S0110000_20, Object obj) {
        Data data = (Data) ((C0IQ9) obj).LIZ;
        if (data != 0) {
            AssetInfoComponent assetInfoComponent = (AssetInfoComponent) aLambdaS90S0110000_20.l0;
            boolean z = aLambdaS90S0110000_20.z1;
            assetInfoComponent.z = data;
            assetInfoComponent.LJJLI(data, z);
            assetInfoComponent.LJJL(data, z);
            if (!z) {
                assetInfoComponent.LJJLIIIJ(data.LIZIZ());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0110000_20(boolean z, C845450WzM c845450WzM, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c845450WzM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0110000_20(boolean z, Context context, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0110000_20(boolean z, LunaCustomPlayerViewModel lunaCustomPlayerViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = lunaCustomPlayerViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0110000_20(boolean z, MDLunaMainPlayerViewModel mDLunaMainPlayerViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = mDLunaMainPlayerViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0110000_20(boolean z, MDPlayerBaseViewModel mDPlayerBaseViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = mDPlayerBaseViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0110000_20(boolean z, MainPlayerViewModel mainPlayerViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = mainPlayerViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0110000_20(Ref.ObjectRef objectRef, Ref.ObjectRef<EzPagingResult<Long, InterfaceC391130FFc>> objectRef2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = objectRef;
        this.z1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0110000_20(AssetInfoComponent assetInfoComponent, AssetInfoComponent<Data> assetInfoComponent2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = assetInfoComponent;
        this.z1 = assetInfoComponent2;
    }
}
