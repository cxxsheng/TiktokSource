package com.ss.android.socialbase.downloader.utils;

/* loaded from: classes35.dex */
public class DownloadStenographer {
    public int count;
    public Node head;
    public int maxCount;
    public Node tail;

    public static class Node {
        public long curBytes;
        public Node next;
        public Node prev;
        public long when;

        public Node() {
        }
    }

    public DownloadStenographer() {
        this.maxCount = 10;
    }

    private Node obtainNode() {
        Node node;
        int i = this.count;
        if (i >= this.maxCount && (node = this.tail) != null) {
            Node node2 = node.prev;
            node.prev = null;
            this.tail = node2;
            if (node2 != null) {
                node2.next = null;
            }
            return node;
        }
        this.count = i + 1;
        return new Node();
    }

    public DownloadStenographer(int i) {
        this.maxCount = i > 20 ? 20 : i;
    }

    private Node findFirstNodeNearWhen(long j) {
        Node node = this.head;
        Node node2 = null;
        while (true) {
            if (node == null) {
                break;
            }
            if (node.when > j) {
                node2 = node;
                node = node.next;
            } else {
                if (node2 == null || node == node2 || j - node.when >= node2.when - j) {
                    break;
                }
                return node;
            }
        }
        return node2;
    }

    public long getRecentDownloadSpeed(long j, long j2) {
        synchronized (this) {
            Node node = this.head;
            if (node == null) {
                return -1L;
            }
            Node nodeFindFirstNodeNearWhen = findFirstNodeNearWhen(j);
            if (nodeFindFirstNodeNearWhen == null) {
                return -1L;
            }
            long j3 = node.curBytes - nodeFindFirstNodeNearWhen.curBytes;
            long j4 = j2 - nodeFindFirstNodeNearWhen.when;
            if (j3 < 0 || j4 <= 0) {
                return -1L;
            }
            return j3 / j4;
        }
    }

    public boolean markProgress(long j, long j2) {
        synchronized (this) {
            Node node = this.head;
            if (node != null) {
                if (j >= node.curBytes && j2 >= node.when) {
                    Node node2 = node.next;
                    if (node2 != null && j2 - node2.when < 1000) {
                        node.curBytes = j;
                        node.when = j2;
                        return true;
                    }
                } else {
                    return false;
                }
            }
            Node nodeObtainNode = obtainNode();
            nodeObtainNode.curBytes = j;
            nodeObtainNode.when = j2;
            if (node != null) {
                nodeObtainNode.next = node;
                node.prev = nodeObtainNode;
            }
            this.head = nodeObtainNode;
            return true;
        }
    }
}
