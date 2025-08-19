package kotlin.jvm.internal;

import X.C424230GdW;
import X.C430550Gni;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditItemViewHolder;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS58S0301000_9 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLLLL((MaterialDetail) aLambdaS58S0301000_9.l1, (C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0), aLambdaS58S0301000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLLLL((MaterialDetail) aLambdaS58S0301000_9.l1, (C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0), aLambdaS58S0301000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLLLL((MaterialDetail) aLambdaS58S0301000_9.l1, (C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0), aLambdaS58S0301000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLLLL((MaterialDetail) aLambdaS58S0301000_9.l1, (C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0), aLambdaS58S0301000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLZ((MaterialDetail) aLambdaS58S0301000_9.l1, aLambdaS58S0301000_9.i3, ((C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0)).b);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLLLL((MaterialDetail) aLambdaS58S0301000_9.l1, (C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0), aLambdaS58S0301000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        ((InspireRVAdapter) aLambdaS58S0301000_9.l2).LLLLLL((MaterialDetail) aLambdaS58S0301000_9.l1, (C424230GdW) ((RecyclerView.ViewHolder) aLambdaS58S0301000_9.l0), aLambdaS58S0301000_9.i3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0301000_9 aLambdaS58S0301000_9) {
        String string;
        ((Ref.BooleanRef) aLambdaS58S0301000_9.l0).element = false;
        FragmentActivity fragmentActivityH2 = ((CoCreatorEditItemViewHolder) aLambdaS58S0301000_9.l2).h2();
        if (fragmentActivityH2 != null) {
            CoCreatorEditItemViewHolder coCreatorEditItemViewHolder = (CoCreatorEditItemViewHolder) aLambdaS58S0301000_9.l2;
            C430550Gni c430550Gni = (C430550Gni) aLambdaS58S0301000_9.l1;
            int i = aLambdaS58S0301000_9.i3;
            if (SettingsManager.getInstance().getBooleanValue("coproduce_search_view_use_full_page", false) && !coCreatorEditItemViewHolder.f) {
                int iLIZIZ = coCreatorEditItemViewHolder.c.get(i).LIZIZ();
                List<CoCreatorRoleStruct> list = coCreatorEditItemViewHolder.c;
                c430550Gni.getClass();
                string = fragmentActivityH2.getString(R.string.__res_0x7f118ca8, String.valueOf(C430550Gni.al1(iLIZIZ, list)));
            } else {
                string = fragmentActivityH2.getString(R.string.__res_0x7f11155c);
            }
            Intrinsics.checkNotNull(string);
            CreativeStyleToastFactory.LIZLLL(fragmentActivityH2, string, CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0301000_9(InspireRVAdapter inspireRVAdapter, MaterialDetail materialDetail, int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = inspireRVAdapter;
        this.l1 = materialDetail;
        this.i3 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0301000_9(InspireRVAdapter inspireRVAdapter, MaterialDetail materialDetail, RecyclerView.ViewHolder viewHolder, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = inspireRVAdapter;
        this.l1 = materialDetail;
        this.l0 = viewHolder;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0301000_9(Ref.BooleanRef booleanRef, CoCreatorEditItemViewHolder coCreatorEditItemViewHolder, C430550Gni c430550Gni, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = booleanRef;
        this.l2 = coCreatorEditItemViewHolder;
        this.l1 = c430550Gni;
        this.i3 = i;
    }
}
