package com.bytedance.android.livesdk.share;

import X.C04T1;
import X.C1621630sBy;
import X.C1713006gX;
import X.C1873907Fm;
import X.C1874307Fq;
import X.C1874407Fr;
import X.InterfaceC1874207Fp;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ConversationCoreInfo;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.share.FansGroupDialog;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class FansGroupDialog extends CommonBottomDialog {
    public Set<String> chosenIds;
    public final List<ConversationCoreInfo> data;
    public final String shareText;
    public final String videoPath;
    public static final C1874307Fq Companion = new Object() { // from class: X.07Fq
    };
    public static float SPACE_WITH_BTN = C1621630sBy.LIZIZ(28.0f);
    public static float SPACE_NO_BTN = C1621630sBy.LIZIZ(12.0f);

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3974;
    }

    private final List<ConversationCoreInfo> initData() {
        List<ConversationCoreInfo> list = this.data;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((ConversationCoreInfo) it.next()).isChosen = false;
            }
        }
        return this.data;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        IShareGuideService iShareGuideService;
        super.dismiss();
        C04T1 c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ();
        if (c04t1LIZIZ != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null) {
            iShareGuideService.markShow(false);
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(30000L, false, false, AFLambdaS299S0000000_3.get$arr$(336));
    }

    public final void sendVideoToFansGroup() {
        String str;
        Set<String> set = this.chosenIds;
        if (set != null && (str = this.videoPath) != null && !set.isEmpty() && !Intrinsics.areEqual(str, "")) {
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            List<String> fansGroupIdList = CollectionsKt___CollectionsKt.toList(set);
            Intrinsics.checkNotNullParameter(fansGroupIdList, "fansGroupIdList");
            c1873907Fm.LJ = fansGroupIdList;
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.videoPath);
            c1873907Fm.LJFF = arrayList;
            c1873907Fm.LJIIIZ = new ALambdaS476S0200000_3(this, (FansGroupDialog) set, (Set<String>) 116);
            iLiveShareService.share(c1873907Fm.LIZ(), "FansGroupDialog", LiveShareType.SHARE_VIDEO2FANSGROUP, null);
            ToastUtil.centerToast(R.string.__res_0x7f119a09);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        final TextView textView;
        RecyclerView recyclerView;
        final View viewFindViewById2;
        IShareGuideService iShareGuideService;
        super.onCreate(bundle);
        C04T1 c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ();
        if (c04t1LIZIZ != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null) {
            iShareGuideService.markShow(true);
        }
        setCancelable(true);
        List<ConversationCoreInfo> listInitData = initData();
        if (listInitData == null || (viewFindViewById = findViewById(R.id.mgx)) == null || (textView = (TextView) findViewById(R.id.cdv)) == null || (recyclerView = (RecyclerView) findViewById(R.id.wlx)) == null || (viewFindViewById2 = findViewById(R.id.a5u)) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 826));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 827));
        textView.setVisibility(8);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1874407Fr c1874407Fr = new C1874407Fr(context, listInitData);
        recyclerView.setAdapter(c1874407Fr);
        c1874407Fr.c = new InterfaceC1874207Fp() { // from class: X.07Fn
            @Override // X.InterfaceC1874207Fp
            public final void LIZ(Set<String> groups) {
                Intrinsics.checkNotNullParameter(groups, "groups");
                this.LIZ.chosenIds = groups;
                if (!groups.isEmpty()) {
                    textView.setVisibility(0);
                    View view = viewFindViewById2;
                    FansGroupDialog.Companion.getClass();
                    LayoutParamExtensionsKt.LJIIJ(view, (int) FansGroupDialog.SPACE_WITH_BTN);
                    return;
                }
                textView.setVisibility(8);
                View view2 = viewFindViewById2;
                FansGroupDialog.Companion.getClass();
                LayoutParamExtensionsKt.LJIIJ(view2, (int) FansGroupDialog.SPACE_NO_BTN);
            }
        };
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        final int iLIZIZ = (int) C1621630sBy.LIZIZ(20.0f);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ) { // from class: X.07Fo
            public final int a;

            {
                this.a = iLIZIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.left = this.a;
                if (parent.getAdapter() != null && parent.getChildAdapterPosition(view) == r0.getItemCount() - 1) {
                    outRect.right = this.a * 2;
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FansGroupDialog(Context context, List<? extends ConversationCoreInfo> list, String str, String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = list;
        this.videoPath = str;
        this.shareText = str2;
    }
}
