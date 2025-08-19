package com.bytedance.android.xr.fusion.feedshare;

import X.C1273404rp;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.SeekBar;
import android.widget.TextView;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrEffectGameRequiredAbility;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrModifyVolumeDialog extends BottomSheetDialog {
    public final boolean isFeedShare;
    public View mContainerView;
    public int mMicVolumeOriginValue;
    public XrSeekBarWithProgress mMicVolumeSeekBar;
    public int mVideoVolumeOriginValue;
    public XrSeekBarWithProgress mVideoVolumeSeekBar;
    public final XrRoomInfo roomInfo;
    public final View view;

    public final XrRoomInfo getRoomInfo() {
        return this.roomInfo;
    }

    public final View getView() {
        return this.view;
    }

    public final boolean isFeedShare() {
        return this.isFeedShare;
    }

    private final void initGameAudioModifyView() {
        int i;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrGameSceneManager xrGameSceneManagerLJIJJLI2;
        TextView textView = (TextView) findViewById(R.id._4j4_res_0x7f0ac63f);
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f11ba41));
        }
        this.mMicVolumeSeekBar = (XrSeekBarWithProgress) findViewById(R.id.qyw);
        this.mVideoVolumeSeekBar = (XrSeekBarWithProgress) findViewById(R.id._4kq_res_0x7f0ac659);
        XrRoomInfo xrRoomInfo = this.roomInfo;
        int i2 = 0;
        if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI2 = xrRoomInfo.LJIJJLI()) != null) {
            i = xrGameSceneManagerLJIJJLI2.LJIIJJI;
        } else {
            i = 0;
        }
        this.mMicVolumeOriginValue = i;
        XrRoomInfo xrRoomInfo2 = this.roomInfo;
        if (xrRoomInfo2 != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo2.LJIJJLI()) != null) {
            i2 = xrGameSceneManagerLJIJJLI.LJIIL;
        }
        this.mVideoVolumeOriginValue = i2;
        XrSeekBarWithProgress xrSeekBarWithProgress = this.mMicVolumeSeekBar;
        if (xrSeekBarWithProgress != null) {
            xrSeekBarWithProgress.LIZIZ(this.mMicVolumeOriginValue);
        }
        XrSeekBarWithProgress xrSeekBarWithProgress2 = this.mVideoVolumeSeekBar;
        if (xrSeekBarWithProgress2 != null) {
            xrSeekBarWithProgress2.LIZIZ(this.mVideoVolumeOriginValue);
        }
        XrSeekBarWithProgress xrSeekBarWithProgress3 = this.mMicVolumeSeekBar;
        if (xrSeekBarWithProgress3 != null) {
            xrSeekBarWithProgress3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0xDH
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                    XrGameSceneManager xrGameSceneManagerLJIJJLI3;
                    XrGameSceneManager xrGameSceneManagerLJIJJLI4;
                    Integer numValueOf;
                    XrRoomInfo roomInfo = this.a.getRoomInfo();
                    if (roomInfo != null && (xrGameSceneManagerLJIJJLI4 = roomInfo.LJIJJLI()) != null && (numValueOf = Integer.valueOf(i3)) != null) {
                        numValueOf.intValue();
                        xrGameSceneManagerLJIJJLI4.LJIIJJI = numValueOf.intValue();
                        IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = xrGameSceneManagerLJIJJLI4.LJ;
                        if (iXrEffectGameRequiredAbility != null) {
                            iXrEffectGameRequiredAbility.setRemoteAudioPlaybackVolume(numValueOf.intValue());
                        }
                    }
                    XrRoomInfo roomInfo2 = this.a.getRoomInfo();
                    if (roomInfo2 != null && (xrGameSceneManagerLJIJJLI3 = roomInfo2.LJIJJLI()) != null) {
                        xrGameSceneManagerLJIJJLI3.LJIILIIL = true;
                    }
                }
            });
        }
        XrSeekBarWithProgress xrSeekBarWithProgress4 = this.mVideoVolumeSeekBar;
        if (xrSeekBarWithProgress4 != null) {
            xrSeekBarWithProgress4.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0xDI
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                    XrGameSceneManager xrGameSceneManagerLJIJJLI3;
                    Integer numValueOf;
                    IXrAudioPlayerAbility gameEffectAudioPlayer;
                    XrRoomInfo roomInfo = this.a.getRoomInfo();
                    if (roomInfo != null && (xrGameSceneManagerLJIJJLI3 = roomInfo.LJIJJLI()) != null && (numValueOf = Integer.valueOf(i3)) != null) {
                        numValueOf.intValue();
                        xrGameSceneManagerLJIJJLI3.LJIIL = numValueOf.intValue();
                        IXrEffectGameRequiredAbility iXrEffectGameRequiredAbility = xrGameSceneManagerLJIJJLI3.LJ;
                        if (iXrEffectGameRequiredAbility != null && (gameEffectAudioPlayer = iXrEffectGameRequiredAbility.getGameEffectAudioPlayer()) != null) {
                            gameEffectAudioPlayer.setEffectVolume(numValueOf.intValue());
                        }
                    }
                }
            });
        }
    }

    private final void initFeedShareAudioModifyView() {
        int i;
        int i2;
        TextView textView = (TextView) findViewById(R.id._4j4_res_0x7f0ac63f);
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f11ba65));
        }
        this.mMicVolumeSeekBar = (XrSeekBarWithProgress) findViewById(R.id.qyw);
        this.mVideoVolumeSeekBar = (XrSeekBarWithProgress) findViewById(R.id._4kq_res_0x7f0ac659);
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo != null) {
            i = xrFeedShareLocalInfo.LJIIJJI;
        } else {
            i = 0;
        }
        this.mMicVolumeOriginValue = i;
        XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
        if (xrFeedShareLocalInfo2 != null) {
            i2 = xrFeedShareLocalInfo2.LJIIL;
        } else {
            i2 = 0;
        }
        this.mVideoVolumeOriginValue = i2;
        XrSeekBarWithProgress xrSeekBarWithProgress = this.mMicVolumeSeekBar;
        if (xrSeekBarWithProgress != null) {
            xrSeekBarWithProgress.LIZIZ(this.mMicVolumeOriginValue);
        }
        XrSeekBarWithProgress xrSeekBarWithProgress2 = this.mVideoVolumeSeekBar;
        if (xrSeekBarWithProgress2 != null) {
            xrSeekBarWithProgress2.LIZIZ(this.mVideoVolumeOriginValue);
        }
        XrFeedShareSceneManager.LJJJJLL(Integer.valueOf(this.mMicVolumeOriginValue), false);
        XrFeedShareSceneManager.LJJJJZ(Integer.valueOf(this.mVideoVolumeOriginValue), false);
        XrSeekBarWithProgress xrSeekBarWithProgress3 = this.mMicVolumeSeekBar;
        if (xrSeekBarWithProgress3 != null) {
            xrSeekBarWithProgress3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0xDG
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                    XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                    Integer numValueOf = Integer.valueOf(i3);
                    xrFeedShareSceneManager.getClass();
                    XrFeedShareSceneManager.LJJJJLL(numValueOf, true);
                    XrFeedShareLocalInfo xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo3 != null) {
                        xrFeedShareLocalInfo3.LJIILL = true;
                    }
                    XrFeedShareLocalInfo xrFeedShareLocalInfo4 = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo4 != null) {
                        xrFeedShareLocalInfo4.LJIILLIIL = true;
                    }
                }
            });
        }
        XrSeekBarWithProgress xrSeekBarWithProgress4 = this.mVideoVolumeSeekBar;
        if (xrSeekBarWithProgress4 != null) {
            xrSeekBarWithProgress4.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0xDJ
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                    XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                    Integer numValueOf = Integer.valueOf(i3);
                    xrFeedShareSceneManager.getClass();
                    XrFeedShareSceneManager.LJJJJZ(numValueOf, true);
                    XrFeedShareLocalInfo xrFeedShareLocalInfo3 = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo3 != null) {
                        xrFeedShareLocalInfo3.LJIILL = true;
                    }
                    XrFeedShareLocalInfo xrFeedShareLocalInfo4 = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo4 != null) {
                        xrFeedShareLocalInfo4.LJIILJJIL = true;
                    }
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d453c);
        if (!this.isFeedShare) {
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, UIUtils.getScreenHeight(getContext()));
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawableResource(R.color.__res_0x7f060265);
            }
        }
        View viewFindViewById = findViewById(R.id.emv);
        this.mContainerView = viewFindViewById;
        if (viewFindViewById != null) {
            C1273404rp.LIZ(this, viewFindViewById);
        }
        if (this.isFeedShare) {
            initFeedShareAudioModifyView();
        } else {
            initGameAudioModifyView();
        }
        View view = this.mContainerView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xDF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent;
                    int measuredHeight;
                    View view2 = this.a.mContainerView;
                    if (view2 != null) {
                        parent = view2.getParent();
                    } else {
                        parent = null;
                    }
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
                    if (bottomSheetBehaviorFrom != null) {
                        View view3 = this.a.mContainerView;
                        if (view3 != null) {
                            measuredHeight = view3.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        bottomSheetBehaviorFrom.setPeekHeight(measuredHeight);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrModifyVolumeDialog(Context context, XrRoomInfo xrRoomInfo, boolean z, View view) {
        super(context, R.style.__res_0x7f120cfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.roomInfo = xrRoomInfo;
        this.isFeedShare = z;
        this.view = view;
    }
}
