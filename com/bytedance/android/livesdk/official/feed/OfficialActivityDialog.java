package com.bytedance.android.livesdk.official.feed;

import X.C07PW;
import X.C07PX;
import X.C07PY;
import X.C09Z0;
import X.C1419405aH;
import X.C1478810oTc;
import X.C1575390qzO;
import X.C1621630sBy;
import X.C1713006gX;
import X.C1777206qt;
import X.C1777406qv;
import X.C2488309iI;
import X.C278460Aoz;
import X.C285720B1r;
import X.C305220Br3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes34.dex */
public class OfficialActivityDialog extends LiveDialogFragment {
    public DataCenter mDataCenter;
    public boolean mIsVertical;
    public boolean mIsViewValid;
    public List<C09Z0> mRecommendRooms;
    public C2488309iI mRecommendUserMessage;
    public int contentType = 1;
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mIsViewValid = false;
        this.compositeDisposable.clear();
    }

    public OfficialActivityDialog() {
        setNoTitleAndCancelOutside(true);
    }

    public static OfficialActivityDialog createActivityDialog(boolean z) {
        OfficialActivityDialog officialActivityDialog = new OfficialActivityDialog();
        officialActivityDialog.mIsVertical = z;
        officialActivityDialog.contentType = 1;
        officialActivityDialog.setVertical(z);
        return officialActivityDialog;
    }

    private void onDismissEvent(C1575390qzO c1575390qzO) {
        if (this.mIsViewValid && getContext() != null && c1575390qzO != null) {
            dismiss();
        }
    }

    private void initDialogSize(Window window) {
        if (window != null) {
            if (!this.mIsVertical) {
                setHorizontalDialog(window);
            } else {
                autoVerticalAbsHeight(window);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
        }
    }

    private void initRecommendBg(View view) {
        int i;
        if (this.contentType == 2) {
            if (this.mIsVertical) {
                i = R.drawable.__res_0x7f08618c;
            } else {
                i = R.drawable.__res_0x7f0870ad;
            }
            view.setBackgroundResource(i);
            return;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f086189);
    }

    private void onDismissEvent(C07PW c07pw) {
        if (this.mIsViewValid && getContext() != null && c07pw != null && c07pw.LIZ) {
            dismiss();
        }
    }

    private <T> void registerRxBus(Class<T> cls) {
        this.compositeDisposable.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS91S0100000_3(this, 658)));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.mIsVertical) {
            i = R.style.__res_0x7f120b77;
        } else {
            i = R.style.__res_0x7f120c96;
        }
        setStyle(1, i);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null && (window = dialogOnCreateDialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
            initDialogSize(window);
        }
        return dialogOnCreateDialog;
    }

    private void autoVerticalAbsHeight(Window window) {
        int iIntValue = ((Integer) this.mDataCenter.get("data_abs_bottom_to_video_height", (String) 0)).intValue();
        window.setGravity(80);
        if (this.contentType == 2 && this.mIsVertical) {
            window.setLayout(-1, C07PY.LIZ(this.mRecommendUserMessage, iIntValue));
        } else {
            window.setLayout(-1, -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerRxBus$0(Object obj) {
        if (obj instanceof C1419405aH) {
            onEvent((C1419405aH) obj);
            return;
        }
        if (obj instanceof C1777206qt) {
            onEvent((C1777206qt) obj);
        } else if (obj instanceof C07PW) {
            onDismissEvent((C07PW) obj);
        } else {
            if (!(obj instanceof C1575390qzO)) {
                return;
            }
            onDismissEvent((C1575390qzO) obj);
        }
    }

    private void setHorizontalDialog(Window window) {
        if (this.contentType == 2 && !this.mIsVertical) {
            window.setGravity(8388613);
            window.setLayout(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d35), UIUtils.getScreenHeight(getContext()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d39));
        } else {
            window.setGravity(8388613);
            window.setLayout(-2, -1);
        }
    }

    private void onEvent(C1419405aH c1419405aH) {
        Room room;
        String str;
        if (!this.mIsViewValid || getContext() == null || (room = c1419405aH.LIZ) == null || !room.isPullUrlValid()) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11a314);
            return;
        }
        dismiss();
        Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room);
        if (c1419405aH.LIZJ == 1) {
            str = "live_cell";
        } else {
            str = "video_cell";
        }
        bundleLIZJ.putString("enter_method", str);
        long[] jArr = c1419405aH.LIZIZ;
        if (jArr != null) {
            bundleLIZJ.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
        }
        if (room.getOwner() != null) {
            bundleLIZJ.putString("anchor_id", room.getOwnerUserIdString());
        }
        bundleLIZJ.putLong("from_room_id", room.getId());
        bundleLIZJ.putString("enter_from_merge", "official_room");
        bundleLIZJ.putInt("orientation", room.getOrientation());
        C285720B1r c285720B1r = new C285720B1r(room.getId(), "official_room", bundleLIZJ);
        c285720B1r.LJIIIIZZ = "sourceJumpToOtherOfficialActivityD1";
        RxBus.LIZJ().LIZ(c285720B1r);
    }

    private void onEvent(C1777206qt c1777206qt) {
        C1777406qv c1777406qv;
        User user;
        Room room;
        if (!this.mIsViewValid || getContext() == null || (c1777406qv = c1777206qt.LIZ) == null) {
            return;
        }
        long j = c1777406qv.LIZ;
        String str = "anchor_recommend";
        if (j == 1) {
            Room room2 = c1777406qv.LIZIZ;
            if (room2 == null) {
                return;
            }
            Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room2);
            if (c1777206qt.LIZIZ == 1) {
                str = "live_cell";
            }
            bundleLIZJ.putString("enter_method", str);
            if (room2.getOwner() != null) {
                bundleLIZJ.putString("anchor_id", room2.getOwnerUserIdString());
            }
            DataCenter dataCenter = this.mDataCenter;
            if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
                bundleLIZJ.putLong("from_room_id", room.getId());
            }
            bundleLIZJ.putString("enter_from_merge", "live_detail");
            bundleLIZJ.putInt("orientation", room2.getOrientation());
            bundleLIZJ.putInt("back_source", 5);
            C278460Aoz.LIZIZ(getActivity(), this.mDataCenter, bundleLIZJ);
            C285720B1r c285720B1r = new C285720B1r(room2.getId(), "live_detail", bundleLIZJ);
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherOfficialActivityD2";
            RxBus.LIZJ().LIZ(c285720B1r);
            try {
                dismissAllowingStateLoss();
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.off4.f.off21", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        if (j != 2 || (user = c1777406qv.LIZJ) == null) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put("sec_user_id", user.getSecUid());
        map.put("click_user_position", "anchor_recommend");
        map.put("source", "anchor_recommend");
        map.put("is_from_recommend_dialog", ProfileManager.VERSION);
        C1713006gX.LIZLLL().LIZ().showUserProfile(user.getIdStr(), "half", map);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Fragment c305220Br3;
        super.onViewCreated(view, bundle);
        if (this.contentType == 1) {
            c305220Br3 = new C305220Br3();
        } else {
            DataCenter dataCenter = this.mDataCenter;
            C2488309iI c2488309iI = this.mRecommendUserMessage;
            boolean z = this.mIsVertical;
            C07PX c07px = new C07PX();
            c07px.g = c2488309iI;
            c07px.h = dataCenter;
            c07px.k = z;
            c305220Br3 = c07px;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.jim, c305220Br3);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public static OfficialActivityDialog createRecommendDialog(boolean z, List<C09Z0> list, DataCenter dataCenter) {
        OfficialActivityDialog officialActivityDialog = new OfficialActivityDialog();
        officialActivityDialog.mRecommendRooms = list;
        officialActivityDialog.mIsVertical = z;
        officialActivityDialog.contentType = 2;
        officialActivityDialog.mDataCenter = dataCenter;
        officialActivityDialog.setVertical(z);
        return officialActivityDialog;
    }

    public static OfficialActivityDialog createRecommendUserDialog(boolean z, C2488309iI c2488309iI, DataCenter dataCenter) {
        OfficialActivityDialog officialActivityDialog = new OfficialActivityDialog();
        officialActivityDialog.mRecommendUserMessage = c2488309iI;
        officialActivityDialog.mIsVertical = z;
        officialActivityDialog.contentType = 2;
        officialActivityDialog.mDataCenter = dataCenter;
        officialActivityDialog.setVertical(z);
        return officialActivityDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3a48, viewGroup, false);
        initRecommendBg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mIsViewValid = true;
        registerRxBus(C1419405aH.class);
        registerRxBus(C1777206qt.class);
        registerRxBus(C07PW.class);
        registerRxBus(C1575390qzO.class);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
