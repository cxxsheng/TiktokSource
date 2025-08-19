package com.tt.miniapp.webbridge;

import X.C0JQ4;
import android.text.TextUtils;
import com.tt.miniapp.webbridge.sync.ShowRegionPickerViewHandler;
import com.tt.miniapp.webbridge.sync.camera.InsertCameraHandler;
import com.tt.miniapp.webbridge.sync.camera.RemoveCameraHandler;
import com.tt.miniapp.webbridge.sync.camera.SetCameraZoomHandler;
import com.tt.miniapp.webbridge.sync.camera.StartCameraFrameHandler;
import com.tt.miniapp.webbridge.sync.camera.StopCameraFrameHandler;
import com.tt.miniapp.webbridge.sync.camera.TakePhotoHandler;
import com.tt.miniapp.webbridge.sync.camera.UpdateCameraHandler;
import com.tt.miniapp.webbridge.sync.map.GetCenterLocationHandler;
import com.tt.miniapp.webbridge.sync.map.GetRegionHandler;
import com.tt.miniapp.webbridge.sync.map.GetRotateHandler;
import com.tt.miniapp.webbridge.sync.map.GetScaleHandler;
import com.tt.miniapp.webbridge.sync.map.GetSkewHandler;
import com.tt.miniapp.webbridge.sync.map.IncludePointsHandler;
import com.tt.miniapp.webbridge.sync.map.InsertMapContextHandler;
import com.tt.miniapp.webbridge.sync.map.MoveToLocationHandler;
import com.tt.miniapp.webbridge.sync.map.RemoveMapContextHandler;
import com.tt.miniapp.webbridge.sync.map.TapCustomCalloutHandler;
import com.tt.miniapp.webbridge.sync.map.UpdateMapContextHandler;
import com.tt.miniapp.webbridge.sync.reader.FlipPageInHotZoneHandler;
import com.tt.miniapp.webbridge.sync.reader.InsertNovelRenderHandler;
import com.tt.miniapp.webbridge.sync.reader.OperateNovelContentHandler;
import com.tt.miniapp.webbridge.sync.reader.RemoveNovelRenderHandler;
import com.tt.miniapp.webbridge.sync.reader.SilentRefreshCurrentContentHandler;
import com.tt.miniapp.webbridge.sync.reader.UpdateDataCompleteHandler;
import com.tt.miniapp.webbridge.sync.reader.UpdateElementConfigHandler;
import com.tt.miniapp.webbridge.sync.reader.UpdateNovelRenderHandler;
import com.tt.miniapp.webbridge.sync.reader.UpdateRenderConfigHandler;
import com.tt.miniapp.webbridge.sync.reader.UpdateRenderContentHandler;

/* loaded from: classes4.dex */
public class WebBridgeFlavor {
    public static C0JQ4 invoke(String str) {
        if (TextUtils.equals(str, "insertMap")) {
            return new InsertMapContextHandler();
        }
        if (TextUtils.equals(str, "updateMap")) {
            return new UpdateMapContextHandler();
        }
        if (TextUtils.equals(str, "removeMap")) {
            return new RemoveMapContextHandler();
        }
        if (TextUtils.equals(str, "getCenterLocation")) {
            return new GetCenterLocationHandler();
        }
        if (TextUtils.equals(str, "moveToLocation")) {
            return new MoveToLocationHandler();
        }
        if (TextUtils.equals(str, "getRegion")) {
            return new GetRegionHandler();
        }
        if (TextUtils.equals(str, "getRotate")) {
            return new GetRotateHandler();
        }
        if (TextUtils.equals(str, "getScale")) {
            return new GetScaleHandler();
        }
        if (TextUtils.equals(str, "getSkew")) {
            return new GetSkewHandler();
        }
        if (TextUtils.equals(str, "includePoints")) {
            return new IncludePointsHandler();
        }
        if (TextUtils.equals(str, "showRegionPickerView")) {
            return new ShowRegionPickerViewHandler();
        }
        if (TextUtils.equals(str, "tapCustomCallout")) {
            return new TapCustomCalloutHandler();
        }
        if (TextUtils.equals(str, "insertCamera")) {
            return new InsertCameraHandler();
        }
        if (TextUtils.equals(str, "updateCamera")) {
            return new UpdateCameraHandler();
        }
        if (TextUtils.equals(str, "removeCamera")) {
            return new RemoveCameraHandler();
        }
        if (TextUtils.equals(str, "setCameraZoom")) {
            return new SetCameraZoomHandler();
        }
        if (TextUtils.equals(str, "startCameraFrame")) {
            return new StartCameraFrameHandler();
        }
        if (TextUtils.equals(str, "stopCameraFrame")) {
            return new StopCameraFrameHandler();
        }
        if (TextUtils.equals(str, "takePhoto")) {
            return new TakePhotoHandler();
        }
        if (TextUtils.equals(str, "insertNovelRender")) {
            return new InsertNovelRenderHandler();
        }
        if (TextUtils.equals(str, "removeNovelRender")) {
            return new RemoveNovelRenderHandler();
        }
        if (TextUtils.equals(str, "updateNovelRender")) {
            return new UpdateNovelRenderHandler();
        }
        if (TextUtils.equals(str, "updateRenderContent")) {
            return new UpdateRenderContentHandler();
        }
        if (TextUtils.equals(str, "updateRenderConfig")) {
            return new UpdateRenderConfigHandler();
        }
        if (TextUtils.equals(str, "operateNovelContent")) {
            return new OperateNovelContentHandler();
        }
        if (TextUtils.equals(str, "updateDataComplete")) {
            return new UpdateDataCompleteHandler();
        }
        if (TextUtils.equals(str, "updateElementConfig")) {
            return new UpdateElementConfigHandler();
        }
        if (TextUtils.equals(str, "flipPageInHotZone")) {
            return new FlipPageInHotZoneHandler();
        }
        if (TextUtils.equals(str, "silentRefreshCurrentContent")) {
            return new SilentRefreshCurrentContentHandler();
        }
        return null;
    }
}
