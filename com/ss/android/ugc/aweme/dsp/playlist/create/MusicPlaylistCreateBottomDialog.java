package com.ss.android.ugc.aweme.dsp.playlist.create;

import X.C1900440zRf;
import X.C2189291AfU;
import X.C2190031Agg;
import X.C2190071Agk;
import X.C2190321Ah9;
import X.C835830Wjq;
import X.C969880bEl;
import X.InterfaceC2190141Agr;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.base.ResponseStatus;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS91S0201000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class MusicPlaylistCreateBottomDialog extends BottomSheetDialogFragment {
    public static final C2190031Agg Companion = new C2190031Agg();
    public final InterfaceC2190141Agr callback;
    public Config config;
    public String enterFrom;
    public String enterMethod;
    public String groupId;
    public View mCancelTV;
    public Disposable mDisposable;
    public TextView mFinishedTV;
    public InputMethodManager mInputMethodManager;
    public EditText mPlaylistNameET;
    public ViewGroup mPlaylistPrivateContainer;
    public CheckBox mPrivateListCV;
    public DmtTextView mSynchronizationTips;
    public final Lazy mTextWatcher$delegate;
    public TextView mTitleTV;
    public List<DspMusicItemStruct> musicItems;
    public PageContext pageContext;
    public String playlistActivityName;
    public PublishPlaylistAnchorInfo publishPlaylistAnchorInfo;
    public String queueName;
    public boolean useMiniLuna;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    public static final class Config implements Parcelable {
        public static final Parcelable.Creator<Config> CREATOR = new Parcelable.Creator<Config>() { // from class: X.1Ags
            @Override // android.os.Parcelable.Creator
            public final MusicPlaylistCreateBottomDialog.Config[] newArray(int i) {
                return new MusicPlaylistCreateBottomDialog.Config[i];
            }

            @Override // android.os.Parcelable.Creator
            public final MusicPlaylistCreateBottomDialog.Config createFromParcel(Parcel parcel) {
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new MusicPlaylistCreateBottomDialog.Config(z, parcel.readString(), parcel.readString());
            }
        };
        public final boolean a;
        public final String b;
        public final String c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.a == config.a && Intrinsics.areEqual(this.b, config.b) && Intrinsics.areEqual(this.c, config.c);
        }

        public final int hashCode() {
            int i = (this.a ? 1231 : 1237) * 31;
            String str = this.b;
            int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(disableSetPrivacy=");
            sb.append(this.a);
            sb.append(", titleText=");
            sb.append(this.b);
            sb.append(", finishBtnText=");
            sb.append(this.c);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.a ? 1 : 0);
            dest.writeString(this.b);
            dest.writeString(this.c);
        }

        public Config() {
            this(false, null, null);
        }

        public Config(boolean z, String str, String str2) {
            this.a = z;
            this.b = str;
            this.c = str2;
        }
    }

    public MusicPlaylistCreateBottomDialog() {
        this(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dispose();
    }

    private final void dispose() {
        Disposable disposable = this.mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    private final C2190071Agk getMTextWatcher() {
        return (C2190071Agk) this.mTextWatcher$delegate.getValue();
    }

    public final void reShowSoftInput() {
        EditText editText = this.mPlaylistNameET;
        if (editText != null) {
            editText.requestFocus();
        }
        EditText editText2 = this.mPlaylistNameET;
        if (editText2 != null) {
            TimonTransmit.android_view_View_postDelayed(editText2, new Runnable() { // from class: X.1Agl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MusicPlaylistCreateBottomDialog musicPlaylistCreateBottomDialog = this.a;
                    InputMethodManager inputMethodManager = musicPlaylistCreateBottomDialog.mInputMethodManager;
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(musicPlaylistCreateBottomDialog.mPlaylistNameET, 0);
                    }
                }
            }, 100L);
        }
    }

    public final void onFinishClick() {
        Editable text;
        EditText editText = this.mPlaylistNameET;
        MusicLoadingDialog musicLoadingDialog = null;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        CheckBox checkBox = this.mPrivateListCV;
        int i = 0;
        if (checkBox == null || !checkBox.isChecked()) {
            i = 2;
        }
        if (TextUtils.isEmpty(strValueOf)) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116054).show();
            return;
        }
        Context context = getContext();
        if (context != null) {
            musicLoadingDialog = new MusicLoadingDialog(context, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(musicLoadingDialog);
        }
        dispose();
        this.mDisposable = DspRepository.LIZ(strValueOf, i, this.musicItems, null, null, this.useMiniLuna, 48).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS91S0201000_46(musicLoadingDialog, this, i, 2), 51), new AConsumerS110S0100000_23((Function1) new ALambdaS91S0201000_46(musicLoadingDialog, this, i, 3), 51));
        SecApiImpl.LIZ().reportData("douyin_playlist_create");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindView() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog.bindView():void");
    }

    public MusicPlaylistCreateBottomDialog(InterfaceC2190141Agr interfaceC2190141Agr) {
        this.callback = interfaceC2190141Agr;
        this.enterFrom = "";
        this.mTextWatcher$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 376));
    }

    public final C969880bEl getCreatePlaylistMsg(Throwable th) {
        if (th == null) {
            return new C969880bEl(0, false, getString(R.string.__res_0x7f115738));
        }
        if (th instanceof ApiServerException) {
            return getToastMsg((ApiServerException) th);
        }
        Throwable cause = th.getCause();
        if (cause instanceof ApiServerException) {
            return getToastMsg((ApiServerException) cause);
        }
        return new C969880bEl(0, false, getString(R.string.__res_0x7f115738));
    }

    private final C969880bEl getToastMsg(ApiServerException apiServerException) {
        if (apiServerException.getErrorCode() == 1000014 && this.useMiniLuna) {
            return new C969880bEl(apiServerException.getErrorCode(), true, C1900440zRf.LJFF(R.string.__res_0x7f115c01));
        }
        if (apiServerException.getErrorCode() == 1000043 && this.useMiniLuna) {
            return new C969880bEl(apiServerException.getErrorCode(), true, C1900440zRf.LJFF(R.string.__res_0x7f115c02));
        }
        return new C969880bEl(apiServerException.getErrorCode(), false, apiServerException.getErrorMsg());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        List<DspMusicItemStruct> list;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("KEY_SPECIAL_ENTER_FROM", this.enterFrom);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.enterFrom = string;
            this.enterMethod = arguments.getString("KEY_SPECIAL_ENTER_METHOD");
            this.pageContext = (PageContext) arguments.getParcelable("EXTRA_KEY_PAGE_CONTEXT");
            Serializable serializable = arguments.getSerializable("KEY_SPECIAL_MUSIC_ITEMS");
            if (serializable instanceof List) {
                list = (List) serializable;
            } else {
                list = null;
            }
            this.musicItems = list;
            this.queueName = arguments.getString("KEY_SPECIAL_QUEUE_NAME");
            this.groupId = arguments.getString("KEY_SPECIAL_GROUP_ID");
            this.config = (Config) arguments.getParcelable("KEY_SPECIAL_CONFIG");
            this.publishPlaylistAnchorInfo = (PublishPlaylistAnchorInfo) arguments.getParcelable("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO");
            this.playlistActivityName = arguments.getString("KEY_SPECIAL_PLAYLIST_ACTIVITY_NAME");
            this.useMiniLuna = arguments.getBoolean("mini_luna");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        bindView();
        if (this.useMiniLuna) {
            MiniLunaCommonParams params = C2189291AfU.LIZ(this.pageContext, DspType.MINI);
            Intrinsics.checkNotNullParameter(params, "params");
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, params);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_create_playlist", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniLunaClickCreatePlaylist", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;)V", "0");
            return;
        }
        String enterFrom = this.enterFrom;
        String str = this.enterMethod;
        String str2 = this.queueName;
        String str3 = this.groupId;
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.publishPlaylistAnchorInfo;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("queue_name", str2);
        eventMapBuilderNewBuilder.appendParam("previous_page", MusicLoggerUtil.LIZ);
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_playlist_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistCreate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onCreateResponseSuccess(MusicPlaylistCreateResponse musicPlaylistCreateResponse, int i) {
        Editable text;
        int i2;
        Context context = getContext();
        if (context != null) {
            SongListStatusInfo playlistStatus = musicPlaylistCreateResponse.getPlaylistStatus();
            if (playlistStatus != null && playlistStatus.getStatus() == 4) {
                String errReason = playlistStatus.getErrReason();
                C835830Wjq c835830Wjq = new C835830Wjq(context);
                c835830Wjq.LIZIZ.setImageResource(R.drawable.__res_0x7f08456e);
                c835830Wjq.LIZ.setText(errReason);
                c835830Wjq.LIZ(51.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(c835830Wjq);
                reShowSoftInput();
            } else {
                String playListId = musicPlaylistCreateResponse.getPlayListId();
                String str = "";
                if (playListId == null) {
                    playListId = "";
                }
                SongListInfo songListInfo = new SongListInfo(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null);
                songListInfo.setId(playListId);
                EditText editText = this.mPlaylistNameET;
                if (editText != null) {
                    text = editText.getText();
                } else {
                    text = null;
                }
                songListInfo.setTitle(String.valueOf(text));
                songListInfo.setPrivacyStatus(i);
                SongListOwnerInfo songListOwnerInfo = new SongListOwnerInfo(null, null, null, null);
                songListOwnerInfo.setUid(AccountProxyService.userService().getCurUserId());
                songListOwnerInfo.setNickname(AccountProxyService.userService().getCurUser().getNickname());
                songListOwnerInfo.setAvatar(AccountProxyService.userService().getCurUser().getAvatarThumb());
                songListOwnerInfo.setSecUid(AccountProxyService.userService().getCurSecUserId());
                songListInfo.setOwnerInfo(songListOwnerInfo);
                MusicPlaylistChangeDispatcher.LIZIZ(playListId, songListInfo);
                dismiss();
                InterfaceC2190141Agr interfaceC2190141Agr = this.callback;
                if (interfaceC2190141Agr != null) {
                    interfaceC2190141Agr.LIZ(songListInfo, musicPlaylistCreateResponse);
                }
                CheckBox checkBox = this.mPrivateListCV;
                if (checkBox != null && checkBox.isChecked()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                if (this.useMiniLuna) {
                    MiniLunaLoggerUtil.LJIILLIIL(playListId, i2, ResponseStatus.SUCCESS, 0, C2189291AfU.LIZ(this.pageContext, DspType.MINI), 8);
                } else {
                    String enterFrom = this.enterFrom;
                    String str2 = this.enterMethod;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = this.queueName;
                    PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = this.publishPlaylistAnchorInfo;
                    String str4 = this.playlistActivityName;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                    eventMapBuilderNewBuilder.appendParam("queue_name", str3);
                    eventMapBuilderNewBuilder.appendParam("privacy_set", i2);
                    eventMapBuilderNewBuilder.appendParam("playlist_id", playListId);
                    eventMapBuilderNewBuilder.appendParam("previous_page", MusicLoggerUtil.LIZ);
                    if (str4 != null) {
                        str = str4;
                    }
                    eventMapBuilderNewBuilder.appendParam("playlist_activity_name", str);
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C2190321Ah9.LIZ(eventMapBuilderNewBuilder, publishPlaylistAnchorInfo);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("new_playlist_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistCreateFinished", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;Ljava/lang/String;)V", "0");
                }
            }
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Boolean.TRUE, musicPlaylistCreateResponse.getPlayListId() + '-' + AccountProxyService.userService().getCurSecUserId());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d23f6, viewGroup, false);
    }
}
